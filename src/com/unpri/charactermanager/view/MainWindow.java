package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private CharacterManager manager;

    private JPanel listPanel;

    private JLabel totalLabel;
    private JLabel highLevelLabel;

    public MainWindow() {

        manager = new CharacterManager();

        setTitle("Character Manager");
        setSize(1300, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();

        refreshList();
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JPanel headerPanel =
                new JPanel(new GridLayout(3, 1));

        headerPanel.setBackground(
                new Color(35, 35, 35)
        );

        JLabel titleLabel =
                new JLabel(
                        "CHARACTER MANAGER",
                        SwingConstants.CENTER
                );

        titleLabel.setForeground(Color.YELLOW);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        totalLabel =
                new JLabel(
                        "",
                        SwingConstants.CENTER
                );

        totalLabel.setForeground(Color.WHITE);

        highLevelLabel =
                new JLabel(
                        "",
                        SwingConstants.CENTER
                );

        highLevelLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel);
        headerPanel.add(totalLabel);
        headerPanel.add(highLevelLabel);

        add(headerPanel, BorderLayout.NORTH);

        listPanel = new JPanel();

        listPanel.setLayout(
                new GridLayout(
                        0,
                        2,
                        10,
                        10
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(listPanel);

        add(
                scrollPane,
                BorderLayout.CENTER
        );

        JPanel southPanel =
                new JPanel(
                        new BorderLayout()
                );

        CharacterFormPanel form =
                new CharacterFormPanel(
                        manager,
                        this::refreshList
                );

        southPanel.add(
                form,
                BorderLayout.NORTH
        );

        JPanel legendPanel =
                new JPanel();

        legendPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Legenda Role"
                )
        );

        legendPanel.add(
                createLegendLabel(
                        "WARRIOR",
                        new Color(220, 53, 69),
                        Color.WHITE
                )
        );

        legendPanel.add(
                createLegendLabel(
                        "MAGE",
                        new Color(111, 66, 193),
                        Color.WHITE
                )
        );

        legendPanel.add(
                createLegendLabel(
                        "ARCHER",
                        new Color(40, 167, 69),
                        Color.WHITE
                )
        );

        legendPanel.add(
                createLegendLabel(
                        "HEALER",
                        new Color(255, 193, 7),
                        Color.BLACK
                )
        );

        southPanel.add(
                legendPanel,
                BorderLayout.SOUTH
        );

        add(
                southPanel,
                BorderLayout.SOUTH
        );
    }

    private JLabel createLegendLabel(
            String text,
            Color bg,
            Color fg
    ) {

        JLabel label =
                new JLabel(" " + text + " ");

        label.setOpaque(true);
        label.setBackground(bg);
        label.setForeground(fg);

        return label;
    }

    private Color getRoleColor(
            CharacterType type
    ) {

        switch (type) {

            case WARRIOR:
                return new Color(
                        220,
                        53,
                        69
                );

            case MAGE:
                return new Color(
                        111,
                        66,
                        193
                );

            case ARCHER:
                return new Color(
                        40,
                        167,
                        69
                );

            case HEALER:
                return new Color(
                        255,
                        193,
                        7
                );

            default:
                return Color.LIGHT_GRAY;
        }
    }

    private void refreshList() {

        listPanel.removeAll();

        int nomor = 1;
        int highLevel = 0;

        for (Character c : manager.getCharacters()) {

            if (c.getLevel() >= 5) {
                highLevel++;
            }

            JPanel card = new JPanel();

            card.setLayout(
                    new GridLayout(
                            3,
                            1
                    )
            );

            card.setBackground(
                    getRoleColor(
                            c.getType()
                    )
            );

            card.setBorder(
                    BorderFactory.createTitledBorder(
                            "#" +
                            nomor +
                            " " +
                            c.getName()
                    )
            );

            JLabel roleLabel =
                    new JLabel(
                            "Role : "
                            + c.getType()
                    );

            JLabel levelLabel =
                    new JLabel(
                            "Level : "
                            + c.getLevel()
                    );

            JLabel nameLabel =
                    new JLabel(
                            "Nama : "
                            + c.getName()
                    );

            roleLabel.setForeground(
                    Color.WHITE
            );

            levelLabel.setForeground(
                    Color.WHITE
            );

            nameLabel.setForeground(
                    Color.WHITE
            );

            card.add(roleLabel);
            card.add(levelLabel);
            card.add(nameLabel);

            listPanel.add(card);

            nomor++;
        }

        totalLabel.setText(
                "Total Character : "
                        + manager.getCharacters().size()
        );

        highLevelLabel.setText(
                "High Level Character (>= 5) : "
                        + highLevel
        );

        listPanel.revalidate();
        listPanel.repaint();
    }
}