package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CharacterManager {
    private final List<Character> characters = new ArrayList<>();

    public void addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }
        if (character.getName() == null || character.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter wajib diisi.");
        }
        if (character.getType() == null) {
            throw new IllegalArgumentException("Tipe karakter wajib dipilih.");
        }
        if (character.getLevel() < 1) {
            throw new IllegalArgumentException("Level karakter minimal 1.");
        }
        characters.add(character);
    }

    public void removeCharacter(Character character) {
        characters.remove(character);
    }

    public List<Character> getAllCharacters() {
        return Collections.unmodifiableList(characters);
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }
        int totalLevel = 0;
        for (Character c : characters) {
            totalLevel += c.getLevel();
        }
        return (double) totalLevel / characters.size();
    }

    public int getTotalCharacters() {
        return characters.size();
    }
}