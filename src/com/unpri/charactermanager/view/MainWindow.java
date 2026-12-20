
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainWindow extends JFrame {

    // Mini-Challenge: level minimal 5
    private static final int CHALLENGE_LEVEL = 5;

    private final CharacterManager manager;

    // Data tambahan untuk tampilan.
    // Model Character tetap tidak diubah.
    private final Map<String, CharacterStats> statsMap;

    public MainWindow() {

        manager = new CharacterManager();
        statsMap = createStats();

        setTitle("Character Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(AppTheme.WINDOW_BACKGROUND);
        mainPanel.setBorder(AppTheme.WINDOW_BORDER);

        // Judul aplikasi
        JLabel title = new JLabel(
                "DAFTAR KARAKTER",
                SwingConstants.CENTER
        );

        title.setFont(AppTheme.TITLE_FONT);
        title.setForeground(AppTheme.PRIMARY);
        title.setOpaque(false);

        mainPanel.add(title, BorderLayout.NORTH);

        // Panel kartu karakter
        JPanel cardPanel = new JPanel(
                new GridLayout(0, 2, 12, 12)
        );

        cardPanel.setBackground(AppTheme.WINDOW_BACKGROUND);
        cardPanel.setOpaque(true);

        // Ambil karakter dari model tanpa mengubah model
        List<Character> characters =
                new ArrayList<>(manager.getCharacters());

        // Karakter keenam
        characters.add(
                new Character("Itachi", 65, CharacterType.MAGE)
        );

        // Tampilkan semua karakter
        for (Character character : characters) {

            JPanel card = createCharacterCard(character);

            cardPanel.add(card);
        }

        // Scroll panel
        JScrollPane scrollPane = new JScrollPane(cardPanel);

        scrollPane.setBorder(AppTheme.NO_BORDER);
        scrollPane.getViewport().setBackground(
                AppTheme.WINDOW_BACKGROUND
        );

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Menghitung rata-rata level semua karakter yang ditampilkan
        double totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        double averageLevel =
                totalLevel / characters.size();

        JLabel averageLabel = new JLabel(
                "Rata-rata Level: "
                + String.format("%.2f", averageLevel),
                SwingConstants.CENTER
        );

        averageLabel.setFont(AppTheme.BODY_FONT);
        averageLabel.setForeground(AppTheme.TEXT);

        mainPanel.add(averageLabel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        // Ukuran jendela menyesuaikan komponen
        pack();

        setLocationRelativeTo(null);
    }

    // Membuat kartu karakter
    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(AppTheme.CARD_BACKGROUND);
        card.setBorder(AppTheme.CARD_BORDER);

        // Wajib opaque agar background kartu terlihat
        card.setOpaque(true);

        // Nama karakter
        JLabel nameLabel = new JLabel(character.getName());

        nameLabel.setFont(AppTheme.TITLE_FONT);
        nameLabel.setForeground(AppTheme.TEXT);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(nameLabel);

        card.add(Box.createVerticalStrut(8));

        // Role karakter
        JLabel roleLabel = new JLabel(
                "ROLE: " + character.getType()
        );

        roleLabel.setFont(AppTheme.BODY_FONT);
        roleLabel.setForeground(AppTheme.ROLE_TEXT);

        roleLabel.setBackground(
                AppTheme.colorFor(character.getType())
        );

        roleLabel.setOpaque(true);
        roleLabel.setBorder(AppTheme.CARD_BORDER);
        roleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(roleLabel);

        card.add(Box.createVerticalStrut(8));

        // Level karakter
        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel()
        );

        levelLabel.setFont(AppTheme.BODY_FONT);
        levelLabel.setForeground(AppTheme.TEXT);

        // Mini-Challenge
        if (character.getLevel() >= CHALLENGE_LEVEL) {

            levelLabel.setForeground(AppTheme.GOLD);
            levelLabel.setFont(AppTheme.CHALLENGE_FONT);
        }

        levelLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(levelLabel);

        card.add(Box.createVerticalStrut(5));

        // HP dan ATK
        CharacterStats stats = statsMap.get(character.getName());

        if (stats != null) {

            JLabel hpLabel = new JLabel(
                    "HP: " + stats.getHp()
            );

            hpLabel.setFont(AppTheme.BODY_FONT);
            hpLabel.setForeground(AppTheme.TEXT);

            JLabel atkLabel = new JLabel(
                    "ATK: " + stats.getAtk()
            );

            atkLabel.setFont(AppTheme.BODY_FONT);
            atkLabel.setForeground(AppTheme.TEXT);

            card.add(hpLabel);
            card.add(atkLabel);

            // Tooltip detail karakter
            String tooltip =
                    "<html>"
                    + "Nama: " + character.getName()
                    + "<br>Role: " + character.getType()
                    + "<br>Level: " + character.getLevel()
                    + "<br>HP: " + stats.getHp()
                    + "<br>ATK: " + stats.getAtk()
                    + "</html>";

            card.setToolTipText(tooltip);
            nameLabel.setToolTipText(tooltip);
        }

        return card;
    }

    // Data HP dan ATK untuk tampilan.
    private Map<String, CharacterStats> createStats() {

        Map<String, CharacterStats> data = new HashMap<>();

        data.put("Naruto", new CharacterStats(1500, 350));
        data.put("Sasuke", new CharacterStats(1400, 400));
        data.put("Sakura", new CharacterStats(1800, 200));
        data.put("Kakashi", new CharacterStats(1600, 380));
        data.put("Hinata", new CharacterStats(1300, 250));
        data.put("Itachi", new CharacterStats(1700, 450));

        return data;
    }

    // Class khusus data tambahan tampilan.
    private static class CharacterStats {

        private final int hp;
        private final int atk;

        public CharacterStats(int hp, int atk) {
            this.hp = hp;
            this.atk = atk;
        }

        public int getHp() {
            return hp;
        }

        public int getAtk() {
            return atk;
        }
    }
}
