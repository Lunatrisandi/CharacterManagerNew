package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters =
            new ArrayList<>();

    // BAGIAN A: IMPLEMENTASI CORE

    public boolean addCharacter(Character character) {

        if (character == null
                || findByName(character.getName()) != null) {
            return false;
        }

        return characters.add(character);
    }

    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character c : characters) {

            if (c.getName().equalsIgnoreCase(name.trim())) {
                return c;
            }
        }

        return null;
    }

    public boolean removeCharacter(String name) {

        Character found = findByName(name);

        return found != null && characters.remove(found);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // BAGIAN B: MINI CHALLENGE

    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0.0;
        }

        long sum = 0;

        for (Character c : characters) {
            sum += c.getLevel();
        }

        return (double) sum / characters.size();
    }

    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        for (Character c : characters) {

            if (c.getType() == type) {
                result.add(c);
            }
        }

        return result;
    }

    // BAGIAN C: FITUR ANALITIK

    /**
     * Mencari karakter dengan level tertinggi.
     *
     * @return karakter berlevel tertinggi atau null
     *         jika daftar karakter kosong
     */
    public Character findStrongestCharacter() {

        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character c : characters) {

            if (c.getLevel() > strongest.getLevel()) {
                strongest = c;
            }
        }

        return strongest;
    }
}