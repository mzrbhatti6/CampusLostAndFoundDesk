package com.ucp.lostfound.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class ClaimDeskView extends JFrame {
    private final JTextField studentNameField = styledField();
    private final JTextField rollNumberField = styledField();
    private final JTextField itemTitleField = styledField();
    private final JComboBox<String> categoryCombo = new JComboBox<>(
        new String[]{"Electronics", "Wallets", "Keys", "Documents"}
    );
    private final JTextField foundDateField = styledField();
    private final JTextField claimDateField = styledField();
    private final JRadioButton matchedRadio = new JRadioButton("Matched", true);
    private final JRadioButton unclaimedRadio = new JRadioButton("Unclaimed");
    private final JTextArea remarksArea = new JTextArea(3, 24);

    private final DefaultTableModel tableModel = new DefaultTableModel(
        new String[]{"Roll No", "Student Name", "Item", "Category", "Status", "Found", "Claim/Return"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable itemTable = new JTable(tableModel);

    private final JLabel totalKpi = new JLabel("0");
    private final JLabel matchedKpi = new JLabel("0");
    private final JLabel unclaimedKpi = new JLabel("0");
    private final JLabel returnedKpi = new JLabel("0");
    private final JLabel statusLabel = new JLabel("Status: Total records = 0");
    private final JTextArea confirmationArea = new JTextArea(2, 60);

    private final JButton logClaimButton = styledButton(
        "Log / Claim Item", ThemePalette.HEADER_ACCENT, Color.WHITE
    );
    private final JButton returnItemButton = styledButton(
        "Return Item", ThemePalette.TEAL_ACCENT, Color.WHITE
    );
    private final JButton resetButton = styledButton(
        "Reset", ThemePalette.NEUTRAL_BTN_BG, ThemePalette.TEXT_PRIMARY
    );
    private final JButton exitButton = styledButton(
        "Exit", ThemePalette.DANGER_BTN_BG, ThemePalette.DANGER_BTN_FG
    );

    public ClaimDeskView() {
        setTitle("Campus Lost & Found Claim Desk");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1080, 700));
        setLayout(new BorderLayout());
        getContentPane().setBackground(ThemePalette.BG_APP);

        ButtonGroup group = new ButtonGroup();
        group.add(matchedRadio);
        group.add(unclaimedRadio);
        matchedRadio.setOpaque(false);
        unclaimedRadio.setOpaque(false);
        matchedRadio.setFont(ThemePalette.FONT_BODY);
        unclaimedRadio.setFont(ThemePalette.FONT_BODY);

        add(buildSidebar(), BorderLayout.WEST);
        add(buildMain(), BorderLayout.CENTER);
        styleTable();

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(210, 0));
        side.setBackground(ThemePalette.SIDEBAR_BG);
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(24, 16, 24, 16));

        JLabel title = new JLabel("UCP Claim Desk");
        title.setForeground(Color.WHITE);
        title.setFont(ThemePalette.FONT_TITLE);

        JLabel sub = new JLabel("SESD3242 • Dashboard");
        sub.setForeground(ThemePalette.SIDEBAR_TEXT_MUTED);
        sub.setFont(ThemePalette.FONT_SUBTITLE);

        JLabel active = new JLabel("  Dashboard");
        active.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        active.setOpaque(true);
        active.setBackground(ThemePalette.HEADER_ACCENT);
        active.setForeground(Color.WHITE);
        active.setFont(new Font("Segoe UI", Font.BOLD, 13));
        active.setBorder(new EmptyBorder(6, 10, 6, 10));

        JLabel info = new JLabel("  MVC • Swing UI");
        info.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        info.setOpaque(true);
        info.setBackground(ThemePalette.SIDEBAR_ITEM);
        info.setForeground(ThemePalette.SIDEBAR_TEXT_MUTED);
        info.setFont(ThemePalette.FONT_BODY);
        info.setBorder(new EmptyBorder(6, 10, 6, 10));

        side.add(title);
        side.add(Box.createVerticalStrut(4));
        side.add(sub);
        side.add(Box.createVerticalStrut(24));
        side.add(active);
        side.add(Box.createVerticalStrut(8));
        side.add(info);
        side.add(Box.createVerticalGlue());

        JLabel credits = new JLabel("<html>Mazhar &bull; Ahmed Ali<br/>Final Project UI</html>");
        credits.setForeground(ThemePalette.SIDEBAR_TEXT_MUTED);
        credits.setFont(ThemePalette.FONT_SUBTITLE);
        side.add(credits);
        return side;
    }

    private JPanel buildMain() {
        JPanel main = new JPanel(new BorderLayout(0, 12));
        main.setOpaque(false);
        main.setBorder(new EmptyBorder(16, 18, 16, 18));

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(buildKpis(), BorderLayout.NORTH);
        top.add(buildForm(), BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);
        main.add(buildTablePanel(), BorderLayout.CENTER);
        main.add(buildFooter(), BorderLayout.SOUTH);
        return main;
    }

    private JPanel buildKpis() {
        JPanel row = new JPanel(new GridLayout(1, 4, 12, 0));
        row.setOpaque(false);
        row.add(kpiCard("Total", totalKpi, ThemePalette.HEADER_ACCENT));
        row.add(kpiCard("Matched", matchedKpi, ThemePalette.SUCCESS_FG));
        row.add(kpiCard("Unclaimed", unclaimedKpi, ThemePalette.WARN_FG));
        row.add(kpiCard("Returned", returnedKpi, ThemePalette.INFO_FG));
        return row;
    }

    private JPanel kpiCard(String label, JLabel value, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 2));
        card.setBackground(ThemePalette.BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
            new EmptyBorder(8, 12, 8, 12)
        ));
        JLabel l = new JLabel(label.toUpperCase());
        l.setFont(new Font("Segoe UI", Font.BOLD, 11));
        l.setForeground(ThemePalette.TEXT_MUTED);
        value.setFont(ThemePalette.FONT_KPI);
        value.setForeground(ThemePalette.TEXT_PRIMARY);
        card.add(l, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildForm() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(ThemePalette.BG_CARD);
        card.setBorder(ThemePalette.cardBorder("Claim Desk Entry"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(card, gbc, 0, 0, "Student Name:", studentNameField);
        addRow(card, gbc, 0, 2, "Roll Number:", rollNumberField);
        addRow(card, gbc, 1, 0, "Item Title:", itemTitleField);
        addRow(card, gbc, 1, 2, "Category:", categoryCombo);
        addRow(card, gbc, 2, 0, "Found Date (YYYY-MM-DD):", foundDateField);
        addRow(card, gbc, 2, 2, "Claim/Return Date:", claimDateField);

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        statusPanel.setOpaque(false);
        statusPanel.add(matchedRadio);
        statusPanel.add(unclaimedRadio);
        addRow(card, gbc, 3, 0, "Item Status:", statusPanel);

        remarksArea.setFont(ThemePalette.FONT_BODY);
        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);
        JScrollPane remarksScroll = new JScrollPane(remarksArea);
        remarksScroll.setBorder(BorderFactory.createLineBorder(ThemePalette.BORDER_SUBTLE));
        addRow(card, gbc, 3, 2, "Remarks:", remarksScroll);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        btns.setOpaque(false);
        btns.add(logClaimButton);
        btns.add(returnItemButton);
        btns.add(resetButton);
        btns.add(exitButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        card.add(btns, gbc);
        return card;
    }

    private void addRow(JPanel p, GridBagConstraints gbc, int r, int c, String text, Component comp) {
        gbc.gridwidth = 1;
        gbc.gridx = c;
        gbc.gridy = r;
        gbc.weightx = 0.15;
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(ThemePalette.TEXT_MUTED);
        p.add(l, gbc);

        gbc.gridx = c + 1;
        gbc.weightx = 0.35;
        p.add(comp, gbc);
    }

    private JPanel buildTablePanel() {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(ThemePalette.BG_CARD);
        card.setBorder(ThemePalette.cardBorder("Logged & Claimed Items"));

        JScrollPane sp = new JScrollPane(itemTable);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createLineBorder(ThemePalette.BORDER_SUBTLE));

        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(ThemePalette.TEXT_MUTED);

        card.add(sp, BorderLayout.CENTER);
        card.add(statusLabel, BorderLayout.SOUTH);
        return card;
    }

    private JPanel buildFooter() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(ThemePalette.BG_CARD);
        card.setBorder(ThemePalette.cardBorder("Confirmation / Details"));
        confirmationArea.setEditable(false);
        confirmationArea.setFont(ThemePalette.FONT_MONO);
        confirmationArea.setBackground(ThemePalette.BG_INPUT_ALT);
        card.add(confirmationArea, BorderLayout.CENTER);
        return card;
    }

    private void styleTable() {
        itemTable.setRowHeight(30);
        itemTable.setFont(ThemePalette.FONT_BODY);
        itemTable.setShowGrid(false);
        itemTable.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader header = itemTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(ThemePalette.BG_INPUT_ALT);
        header.setPreferredSize(new Dimension(0, 34));

        itemTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ThemePalette.BG_INPUT_ALT);
                    c.setForeground(ThemePalette.TEXT_PRIMARY);
                }
                if (col == 4 && value != null) {
                    String s = value.toString();
                    if ("Matched".equalsIgnoreCase(s)) {
                        c.setBackground(ThemePalette.SUCCESS_BG);
                        c.setForeground(ThemePalette.SUCCESS_FG);
                    } else if ("Unclaimed".equalsIgnoreCase(s)) {
                        c.setBackground(ThemePalette.WARN_BG);
                        c.setForeground(ThemePalette.WARN_FG);
                    } else if ("Returned".equalsIgnoreCase(s)) {
                        c.setBackground(ThemePalette.INFO_BG);
                        c.setForeground(ThemePalette.INFO_FG);
                    }
                }
                return c;
            }
        });
    }

    private static JTextField styledField() {
        JTextField f = new JTextField();
        f.setFont(ThemePalette.FONT_BODY);
        f.setPreferredSize(new Dimension(180, 32));
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemePalette.BORDER_SUBTLE, 1, true),
            new EmptyBorder(4, 8, 4, 8)
        ));
        return f;
    }

    private static JButton styledButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(new EmptyBorder(9, 16, 9, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public void refreshStats() {
        int total = tableModel.getRowCount();
        int matched = 0, unclaimed = 0, returned = 0;
        for (int i = 0; i < total; i++) {
            String s = String.valueOf(tableModel.getValueAt(i, 4));
            if ("Matched".equalsIgnoreCase(s)) matched++;
            else if ("Unclaimed".equalsIgnoreCase(s)) unclaimed++;
            else if ("Returned".equalsIgnoreCase(s)) returned++;
        }
        totalKpi.setText(String.valueOf(total));
        matchedKpi.setText(String.valueOf(matched));
        unclaimedKpi.setText(String.valueOf(unclaimed));
        returnedKpi.setText(String.valueOf(returned));
        statusLabel.setText("Status: Total records = " + total);
    }

    public JTextField getStudentNameField() { return studentNameField; }
    public JTextField getRollNumberField() { return rollNumberField; }
    public JTextField getItemTitleField() { return itemTitleField; }
    public JComboBox<String> getCategoryCombo() { return categoryCombo; }
    public JTextField getFoundDateField() { return foundDateField; }
    public JTextField getClaimDateField() { return claimDateField; }
    public JRadioButton getMatchedRadio() { return matchedRadio; }
    public JRadioButton getUnclaimedRadio() { return unclaimedRadio; }
    public JTextArea getRemarksArea() { return remarksArea; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTable getItemTable() { return itemTable; }
    public JLabel getStatusLabel() { return statusLabel; }
    public JTextArea getConfirmationArea() { return confirmationArea; }
    public JButton getLogClaimButton() { return logClaimButton; }
    public JButton getReturnItemButton() { return returnItemButton; }
    public JButton getResetButton() { return resetButton; }
    public JButton getExitButton() { return exitButton; }
}