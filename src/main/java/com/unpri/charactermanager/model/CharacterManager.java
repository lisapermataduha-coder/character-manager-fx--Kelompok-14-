
package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    // Menambahkan karakter
    // Mengembalikan false jika nama sudah digunakan
    public boolean addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException(
                "Karakter tidak boleh null."
            );
        }

        if (isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        return true;
    }

    // Menghapus karakter
    public void removeCharacter(Character character) {
        characters.remove(character);
    }

    // Mengambil salinan daftar karakter
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Menghitung total karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // Memeriksa apakah nama sudah digunakan
    public boolean isNameTaken(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // Menghitung rata-rata level
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }
}
