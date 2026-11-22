package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private List<Character> characters;

    public CharacterManager() {

        characters = new ArrayList<>();

        characters.add(
                new Character(
                        "Arthur",
                        CharacterType.WARRIOR,
                        6
                )
        );

        characters.add(
                new Character(
                        "Lyra",
                        CharacterType.MAGE,
                        5
                )
        );

        characters.add(
                new Character(
                        "Robin",
                        CharacterType.ARCHER,
                        3
                )
        );

        characters.add(
                new Character(
                        "Elena",
                        CharacterType.HEALER,
                        4
                )
        );

        characters.add(
                new Character(
                        "Garrick",
                        CharacterType.WARRIOR,
                        2
                )
        );

        characters.add(
                new Character(
                        "Seraphina",
                        CharacterType.MAGE,
                        8
                )
        );

        characters.add(
                new Character(
                        "Kael",
                        CharacterType.ARCHER,
                        5
                )
        );

        characters.add(
                new Character(
                        "Mirelle",
                        CharacterType.HEALER,
                        1
                )
        );
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public List<Character> getCharacters() {
        return characters;
    }

    public boolean isNameTaken(String name) {

        for (Character c : characters) {

            if (c.getName()
                    .equalsIgnoreCase(name)) {

                return true;
            }
        }

        return false;
    }
}