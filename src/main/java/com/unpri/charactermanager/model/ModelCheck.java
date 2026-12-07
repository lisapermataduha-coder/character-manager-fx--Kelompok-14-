package com.unpri.charactermanager.model;

public class ModelCheck {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        Character c1 = new Character("Arthur", CharacterType.WARRIOR, 10);
        Character c2 = new Character("Merlin", CharacterType.MAGE, 20);

        manager.addCharacter(c1);
        manager.addCharacter(c2);

        System.out.println("Total Karakter : " + manager.getTotalCharacters());
        System.out.println("Rata-rata Level: " + manager.getAverageLevel());
        System.out.println("Daftar Karakter: " + manager.getAllCharacters());
    }
}