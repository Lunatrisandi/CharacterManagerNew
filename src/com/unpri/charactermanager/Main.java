package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        System.out.println("=== BAGIAN A: IMPLEMENTASI CORE ===");

        // Menambahkan karakter

        System.out.println("Tambah Naruto: "
                + manager.addCharacter(
                        new Character(
                                "Naruto",
                                50,
                                CharacterType.WARRIOR)));

        System.out.println("Tambah Sasuke: "
                + manager.addCharacter(
                        new Character(
                                "Sasuke",
                                48,
                                CharacterType.MAGE)));

        System.out.println("Tambah Kakashi: "
                + manager.addCharacter(
                        new Character(
                                "Kakashi",
                                60,
                                CharacterType.WARRIOR)));

        System.out.println("Tambah Legolas: "
                + manager.addCharacter(
                        new Character(
                                "Legolas",
                                55,
                                CharacterType.ARCHER)));

        // Menguji nama duplikat

        System.out.println("Tambah naruto duplikat: "
                + manager.addCharacter(
                        new Character(
                                "naruto",
                                99,
                                CharacterType.MAGE)));

        // Menguji equals

        Character a = new Character(
                "Naruto",
                50,
                CharacterType.WARRIOR);

        Character b = new Character(
                "naruto",
                90,
                CharacterType.MAGE);

        System.out.println("equals nama sama: "
                + a.equals(b));

        System.out.println("Referensi identik (==): "
                + (a == b));

        // Mencari karakter

        System.out.println("Cari Sasuke: "
                + manager.findByName("Sasuke"));

        // Total karakter

        System.out.println("Total: "
                + manager.getTotalCharacters());

        // Menampilkan semua karakter

        System.out.println("Daftar karakter:");

        for (Character c : manager.getAllCharacters()) {
            System.out.println(c);
        }

        // Menguji salinan ArrayList

        ArrayList<Character> copy =
                manager.getAllCharacters();

        copy.clear();

        System.out.println("Ukuran salinan setelah clear: "
                + copy.size());

        System.out.println("Total asli setelah clear salinan: "
                + manager.getTotalCharacters());

        // BAGIAN B

        System.out.println(
                "=== BAGIAN B: MINI CHALLENGE ===");

        System.out.println("Rata-rata level: "
                + manager.getAverageLevel());

        System.out.println("Rata-rata kosong: "
                + new CharacterManager().getAverageLevel());

        System.out.println("Warrior:");

        for (Character c :
                manager.findByType(CharacterType.WARRIOR)) {

            System.out.println(c);
        }

        // BAGIAN C

        System.out.println(
                "=== BAGIAN C: ANALITIK ===");

        System.out.println("Terkuat: "
                + manager.findStrongestCharacter());

        System.out.println("Terkuat ketika kosong: "
                + new CharacterManager()
                        .findStrongestCharacter());

        // REMOVE CHARACTER

        System.out.println("=== REMOVE ===");

        System.out.println("Hapus Sasuke: "
                + manager.removeCharacter("Sasuke"));

        System.out.println("Hapus Sasuke lagi: "
                + manager.removeCharacter("Sasuke"));

        System.out.println("Total akhir: "
                + manager.getTotalCharacters());
    }
}