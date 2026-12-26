package com.ucp.lostfound.view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class ThemePalette {
    // App surfaces
    public static final Color BG_APP = new Color(241, 245, 249);
    public static final Color BG_CARD = Color.WHITE;
    public static final Color BG_INPUT_ALT = new Color(248, 250, 252);
    public static final Color SIDEBAR_BG = new Color(15, 23, 42);
    public static final Color SIDEBAR_ITEM = new Color(30, 41, 59);
    public static final Color SIDEBAR_TEXT_MUTED = new Color(148, 163, 184);

    // Brand & accents
    public static final Color HEADER_ACCENT = new Color(37, 99, 235);
    public static final Color HEADER_ACCENT_HOVER = new Color(29, 78, 216);
    public static final Color TEAL_ACCENT = new Color(15, 118, 110);
    public static final Color TEXT_PRIMARY = new Color(15, 23, 42);
    public static final Color TEXT_MUTED = new Color(100, 116, 139);
    public static final Color BORDER_SUBTLE = new Color(203, 213, 225);

    // Button fills
    public static final Color NEUTRAL_BTN_BG = new Color(226, 232, 240);
    public static final Color DANGER_BTN_BG = new Color(254, 226, 226);
    public static final Color DANGER_BTN_FG = new Color(153, 27, 27);

    // Status pill colors
    public static final Color SUCCESS_BG = new Color(220, 252, 231);
    public static final Color SUCCESS_FG = new Color(22, 101, 52);
    public static final Color WARN_BG = new Color(254, 249, 195);
    public static final Color WARN_FG = new Color(133, 77, 14);
    public static final Color INFO_BG = new Color(224, 242, 254);
    public static final Color INFO_FG = new Color(3, 105, 161);

    // Typography
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_KPI = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_MONO = new Font("Consolas", Font.PLAIN, 12);

    private ThemePalette() {}

    public static Border cardBorder(String title) {
        Border line = BorderFactory.createLineBorder(BORDER_SUBTLE, 1, true);
        Border titled = BorderFactory.createTitledBorder(
            line, title, 0, 0, FONT_SECTION, TEXT_PRIMARY
        );
        return BorderFactory.createCompoundBorder(
            titled, BorderFactory.createEmptyBorder(10, 12, 10, 12)
        );
    }
}