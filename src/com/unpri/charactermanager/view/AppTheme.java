
package com.unpri.charactermanager.view;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.border.Border;

import com.unpri.charactermanager.model.CharacterType;

public final class AppTheme {

    // =========================
    // COLORS
    // =========================

    public static final Color PRIMARY =
            new Color(41, 128, 185);

    public static final Color SUCCESS =
            new Color(46, 204, 113);

    public static final Color DANGER =
            new Color(192, 57, 43);

    public static final Color BACKGROUND =
            new Color(245, 245, 250);

    public static final Color GOLD =
            new Color(212, 175, 55);

    public static final Color TEXT =
            new Color(45, 45, 45);

    public static final Color LIGHT_TEXT =
            new Color(255, 255, 255);

    public static final Color BORDER_COLOR =
            new Color(210, 210, 210);

    // =========================
    // FONTS
    // =========================

    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font TEXT_FONT =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font SMALL_FONT =
            new Font("Monospaced", Font.PLAIN, 12);

    public static final Font BOLD_FONT =
            new Font("SansSerif", Font.BOLD, 16);

    // =========================
    // BORDERS
    // =========================

    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            BORDER_COLOR, 1),
                    BorderFactory.createEmptyBorder(
                            10, 12, 10, 12)
            );

    public static final Border PANEL_BORDER =
            BorderFactory.createEmptyBorder(
                    10, 10, 10, 10);

    public static final Border NO_BORDER =
            BorderFactory.createEmptyBorder();

    // =========================
    // ROLE COLOR
    // =========================

    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return BORDER_COLOR;
        }

        switch (type) {

            case WARRIOR:
                return DANGER;

            case MAGE:
                return PRIMARY;

            case ARCHER:
                return SUCCESS;

            default:
                return BORDER_COLOR;
        }
    }

    private AppTheme() {
        // Utility class.
    }
}
