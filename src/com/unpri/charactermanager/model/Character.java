package com.unpri.charactermanager.model;

import java.util.Locale;

public class Character {

    private final String name;
    private int level;
    private final CharacterType type;

    public Character(String name, int level, CharacterType type) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama tidak boleh kosong");
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Tipe tidak boleh null");
        }

        this.name = name.trim();
        this.type = type;

        setLevel(level);
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public CharacterType getType() {
        return type;
    }

    public void setLevel(int level) {

        if (level < 1) {
            throw new IllegalArgumentException(
                    "Level minimal 1");
        }

        this.level = level;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Character)) {
            return false;
        }

        Character other = (Character) obj;

        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase(Locale.ROOT).hashCode();
    }

    @Override
    public String toString() {

        return "Character{name='" + name
                + "', level=" + level
                + ", type=" + type + "}";
    }
}