
package com.unpri.charactermanager.model;

public class Character {
    private String name;
    private CharacterType type;
    private int level;

    public Character(String name, CharacterType type, int level) {

        // Validasi nama
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama karakter wajib diisi."
            );
        }

        // Validasi tipe karakter
        if (type == null) {
            throw new IllegalArgumentException(
                "Tipe karakter wajib dipilih."
            );
        }

        // Validasi level
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                "Level harus antara 1 sampai 99."
            );
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return name + " [" + type + " - Lv." + level + "]";
    }
}

