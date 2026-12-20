
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {

    private AppTheme() {
    }

    // =========================
    // COLORS (minimal 3)
    // =========================

    public static final Color WINDOW_BACKGROUND =
            new Color(245, 247, 250);

    public static final Color CARD_BACKGROUND =
            new Color(255, 255, 255);

    public static final Color PRIMARY =
            new Color(41, 76, 125);

    public static final Color SECONDARY =
            new Color(80, 120, 170);

    public static final Color GOLD =
            new Color(212, 175, 55);

    public static final Color TEXT =
            new Color(40, 45, 55);

    public static final Color MUTED_TEXT =
            new Color(110, 115, 125);

    public static final Color BORDER_COLOR =
            new Color(215, 220, 230);

    public static final Color ROLE_TEXT =
            Color.WHITE;

    // =========================
    // FONTS (minimal 3)
    // =========================

    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font BODY_FONT =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font SMALL_FONT =
            new Font("Monospaced", Font.PLAIN, 12);

    public static final Font CHALLENGE_FONT =
            new Font("SansSerif", Font.BOLD, 16);

    // =========================
    // BORDERS
    // =========================

    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_COLOR, 1),
                    BorderFactory.createEmptyBorder(12, 12, 12, 12)
            );

    public static final Border WINDOW_BORDER =
            BorderFactory.createEmptyBorder(15, 15, 15, 15);

    public static final Border NO_BORDER =
            BorderFactory.createEmptyBorder();

    // =========================
    // ROLE COLOR MAPPING
    // =========================

    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return SECONDARY;
        }

        switch (type) {
            case WARRIOR:
                return new Color(190, 65, 65);

            case MAGE:
                return new Color(105, 75, 180);

            case ARCHER:
                return new Color(55, 145, 95);

            default:
                return SECONDARY;
        }
    }
}
