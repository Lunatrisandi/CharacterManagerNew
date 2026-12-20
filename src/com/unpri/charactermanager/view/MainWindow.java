
package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class MainWindow extends JFrame {

    // MINI CHALLENGE
    private static final int LEVEL_THRESHOLD = 5;

    private final CharacterManager manager;

    private JPanel characterGrid;

    private JLabel totalLabel;
    private JLabel roleCountLabel;
    private JLabel averageLabel;
    private JLabel highestLabel;

    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.5");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(true);

        initializeComponents();

        setLocationRelativeTo(null);
    }

    // =====================================
    // INITIALIZE COMPONENTS
    // =====================================

    private void initializeComponents() {

        // LAYOUT UTAMA
        JPanel mainPanel = new JPanel(
                new BorderLayout(12, 12));

        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(AppTheme.PANEL_BORDER);

        setContentPane(mainPanel);

        // =================================
        // NORTH: HEADER DAN STATISTIK
        // =================================

        JPanel northPanel = new JPanel();

        northPanel.setLayout(
                new BoxLayout(northPanel, BoxLayout.Y_AXIS));

        northPanel.setBackground(AppTheme.BACKGROUND);

        JLabel titleLabel = new JLabel(
                "DAFTAR KARAKTER",
                SwingConstants.CENTER);

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.PRIMARY);

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        northPanel.add(titleLabel);

        northPanel.add(Box.createVerticalStrut(12));

        // PANEL STATISTIK
        JPanel statisticsPanel = new JPanel(
                new GridLayout(2, 2, 10, 10));

        statisticsPanel.setBackground(AppTheme.BACKGROUND);

        totalLabel = new JLabel("0");
        roleCountLabel = new JLabel("0");
        averageLabel = new JLabel("0.00");
        highestLabel = new JLabel("0");

        statisticsPanel.add(
                createStatCard("TOTAL KARAKTER", totalLabel));

        statisticsPanel.add(
                createStatCard("JENIS ROLE", roleCountLabel));

        statisticsPanel.add(
                createStatCard("RATA-RATA LEVEL", averageLabel));

        statisticsPanel.add(
                createStatCard("LEVEL TERTINGGI", highestLabel));

        northPanel.add(statisticsPanel);

        mainPanel.add(northPanel, BorderLayout.NORTH);

        // =================================
        // CENTER: DAFTAR KARAKTER
        // =================================

        characterGrid = new JPanel(
                new GridLayout(0, 2, 12, 12));

        characterGrid.setBackground(AppTheme.BACKGROUND);

        characterGrid.setBorder(AppTheme.PANEL_BORDER);

        // PANEL PEMBUNGKUS
        JPanel listWrapper = new JPanel(
                new BorderLayout());

        listWrapper.setBackground(AppTheme.BACKGROUND);

        // GRID DITEMPATKAN DI NORTH
        listWrapper.add(characterGrid, BorderLayout.NORTH);

        // SCROLL PANE
        JScrollPane scroll = new JScrollPane(listWrapper);

        scroll.setPreferredSize(
                new Dimension(650, 430));

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        mainPanel.add(scroll, BorderLayout.CENTER);

        // =================================
        // EAST: LEGENDA ROLE
        // =================================

        JPanel legendPanel = new JPanel();

        legendPanel.setLayout(
                new BoxLayout(legendPanel, BoxLayout.Y_AXIS));

        legendPanel.setBackground(AppTheme.BACKGROUND);

        legendPanel.setBorder(AppTheme.PANEL_BORDER);

        JLabel legendTitle = new JLabel("LEGENDA ROLE");

        legendTitle.setFont(AppTheme.BOLD_FONT);

        legendTitle.setForeground(AppTheme.TEXT);

        legendTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        legendPanel.add(legendTitle);

        legendPanel.add(Box.createVerticalStrut(15));

        // DIBUAT DARI ENUM
        for (CharacterType type : CharacterType.values()) {

            JPanel itemPanel = new JPanel(
                    new FlowLayout(FlowLayout.LEFT, 8, 4));

            itemPanel.setBackground(AppTheme.BACKGROUND);

            itemPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JPanel colorBox = new JPanel();

            colorBox.setPreferredSize(
                    new Dimension(20, 20));

            colorBox.setBackground(
                    AppTheme.colorFor(type));

            JLabel roleLabel = new JLabel(type.name());

            roleLabel.setFont(AppTheme.TEXT_FONT);

            roleLabel.setForeground(AppTheme.TEXT);

            itemPanel.add(colorBox);
            itemPanel.add(roleLabel);

            legendPanel.add(itemPanel);

            legendPanel.add(
                    Box.createVerticalStrut(8));
        }

        // GLUE PADA LEGEND PANEL
        legendPanel.add(Box.createVerticalGlue());

        mainPanel.add(legendPanel, BorderLayout.EAST);

        // =================================
        // SOUTH: STATUS BAR
        // =================================

        JPanel statusPanel = new JPanel(
                new BorderLayout());

        statusPanel.setBackground(AppTheme.BACKGROUND);

        statusPanel.setBorder(AppTheme.NO_BORDER);

        statusLabel = new JLabel();

        statusLabel.setFont(AppTheme.SMALL_FONT);

        statusLabel.setForeground(AppTheme.TEXT);

        JLabel versionLabel = new JLabel("v0.5");

        versionLabel.setFont(AppTheme.SMALL_FONT);

        versionLabel.setForeground(AppTheme.PRIMARY);

        statusPanel.add(
                statusLabel, BorderLayout.WEST);

        statusPanel.add(
                versionLabel, BorderLayout.EAST);

        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        // REFRESH DATA
        refreshView();

        // UKURAN JENDELA
        pack();

        setMinimumSize(new Dimension(760, 520));

        setLocationRelativeTo(null);
    }

    // =====================================
    // STATISTIC CARD
    // =====================================

    private JPanel createStatCard(
            String title, JLabel valueLabel) {

        JPanel card = new JPanel(
                new BorderLayout(5, 5));

        card.setBackground(AppTheme.BACKGROUND);

        card.setBorder(AppTheme.CARD_BORDER);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(AppTheme.SMALL_FONT);

        titleLabel.setForeground(AppTheme.TEXT);

        valueLabel.setFont(AppTheme.BOLD_FONT);

        valueLabel.setForeground(AppTheme.PRIMARY);

        card.add(titleLabel, BorderLayout.NORTH);

        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // =====================================
    // CHARACTER CARD
    // =====================================

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(AppTheme.BACKGROUND);

        card.setBorder(AppTheme.CARD_BORDER);

        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        // NAMA
        JLabel nameLabel = new JLabel(
                character.getName());

        nameLabel.setFont(AppTheme.BOLD_FONT);

        nameLabel.setForeground(AppTheme.TEXT);

        // ROLE
        JLabel roleLabel = new JLabel(
                "ROLE: " + character.getType().name());

        roleLabel.setOpaque(true);

        roleLabel.setBackground(
                AppTheme.colorFor(character.getType()));

        roleLabel.setForeground(AppTheme.LIGHT_TEXT);

        roleLabel.setFont(AppTheme.SMALL_FONT);

        roleLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        6, 10, 6, 10));

        // LEVEL
        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel());

        if (character.getLevel() >= LEVEL_THRESHOLD) {

            levelLabel.setFont(AppTheme.BOLD_FONT);

            levelLabel.setForeground(AppTheme.GOLD);

        } else {

            levelLabel.setFont(AppTheme.TEXT_FONT);

            levelLabel.setForeground(AppTheme.TEXT);
        }

        // HP DAN ATK
        int hp = character.getLevel() * 100;

        int atk = character.getLevel() * 20;

        JLabel hpLabel = new JLabel("HP: " + hp);

        JLabel atkLabel = new JLabel("ATK: " + atk);

        hpLabel.setFont(AppTheme.TEXT_FONT);

        atkLabel.setFont(AppTheme.TEXT_FONT);

        hpLabel.setForeground(AppTheme.TEXT);

        atkLabel.setForeground(AppTheme.TEXT);

        // TOOLTIP
        String tooltip =
                "<html>"
                + "Nama: " + character.getName()
                + "<br>Role: " + character.getType()
                + "<br>Level: " + character.getLevel()
                + "<br>HP: " + hp
                + "<br>ATK: " + atk
                + "</html>";

        card.setToolTipText(tooltip);

        nameLabel.setToolTipText(tooltip);

        roleLabel.setToolTipText(tooltip);

        levelLabel.setToolTipText(tooltip);

        hpLabel.setToolTipText(tooltip);

        atkLabel.setToolTipText(tooltip);

        // SUSUN KOMPONEN
        card.add(nameLabel);

        card.add(Box.createVerticalStrut(8));

        card.add(roleLabel);

        card.add(Box.createVerticalStrut(8));

        card.add(levelLabel);

        card.add(Box.createVerticalStrut(5));

        card.add(hpLabel);

        card.add(atkLabel);

        return card;
    }

    // =====================================
    // REFRESH VIEW
    // =====================================

    public void refreshView() {

        List<Character> characters =
                manager.getAllCharacters();

        characterGrid.removeAll();

        int highestLevel = 0;

        for (Character character : characters) {

            characterGrid.add(
                    createCharacterCard(character));

            if (character.getLevel() > highestLevel) {

                highestLevel = character.getLevel();
            }
        }

        // STATISTIK
        totalLabel.setText(
                String.valueOf(
                        manager.getTotalCharacters()));

        roleCountLabel.setText(
                String.valueOf(
                        CharacterType.values().length));

        averageLabel.setText(
                String.format(
                        "%.2f",
                        manager.getAverageLevel()));

        highestLabel.setText(
                String.valueOf(highestLevel));

        // STATUS BAR
        statusLabel.setText(
                "Character Manager | Total: "
                + manager.getTotalCharacters());

        // UPDATE TAMPILAN
        characterGrid.revalidate();

        characterGrid.repaint();
    }
}
