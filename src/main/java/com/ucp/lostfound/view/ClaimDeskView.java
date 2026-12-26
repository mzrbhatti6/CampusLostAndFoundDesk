package com.ucp.lostfound.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClaimDeskView extends JFrame {
    public static final String[] CATEGORIES = {
        "Electronics", "Wallets", "Keys", "Documents"
    };

    private final JTextField nameField = new JTextField(18);
    private final JTextField rollNoField = new JTextField(18);
    private final JTextField itemTitleField = new JTextField(18);
    private final JTextField foundDateField = new JTextField(12);
    private final JTextField claimDateField = new JTextField(12);
    private final JTextArea remarksArea = new JTextArea(3, 22);

    private final JComboBox<String> categoryBox = new JComboBox<>(CATEGORIES);
    private final JRadioButton matchedRadio = new JRadioButton("Matched", true);
    private final JRadioButton unclaimedRadio = new JRadioButton("Unclaimed");
    private final ButtonGroup statusGroup = new ButtonGroup();

    private final JButton claimButton = new JButton("Log / Claim Item");
    private final JButton returnButton = new JButton("Return Item");
    private final JButton resetButton = new JButton("Reset");
    private final JButton exitButton = new JButton("Exit");

    private final JLabel statusInfoLabel = new JLabel("Status: Ready");
    private final JTextArea summaryArea = new JTextArea(3, 40);

    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"Roll No", "Student Name", "Item", "Category", "Status", "Found", "Claim/Return"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable recordsTable = new JTable(tableModel);

    public ClaimDeskView() {
        setTitle("Campus Lost and Found Claim Desk");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        statusGroup.add(matchedRadio);
        statusGroup.add(unclaimedRadio);

        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);

        setLayout(new BorderLayout(10, 10));
        add(buildFormPanel(), BorderLayout.NORTH);
        add(buildCenterPanel(), BorderLayout.CENTER);
        add(buildBottomPanel(), BorderLayout.SOUTH);
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Claim Desk Entry"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addField(panel, gbc, row++, "Student Name:", nameField, "Roll Number:", rollNoField);
        addField(panel, gbc, row++, "Item Title:", itemTitleField, "Category:", categoryBox);
        addField(panel, gbc, row++, "Found Date (YYYY-MM-DD):", foundDateField, "Claim/Return Date:", claimDateField);

        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        panel.add(new JLabel("Item Status:"), gbc);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        radioPanel.add(matchedRadio);
        radioPanel.add(unclaimedRadio);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(radioPanel, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(new JLabel("Remarks:"), gbc);
        gbc.gridx = 3; gbc.weightx = 1;
        panel.add(new JScrollPane(remarksArea), gbc);

        return panel;
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row,
                          String l1, JComponent c1, String l2, JComponent c2) {
        gbc.gridy = row;
        gbc.gridx = 0; gbc.weightx = 0;
        panel.add(new JLabel(l1), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(c1, gbc);
        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(new JLabel(l2), gbc);
        gbc.gridx = 3; gbc.weightx = 1;
        panel.add(c2, gbc);
    }

    private JPanel buildCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Logged & Claimed Items"));
        recordsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(recordsTable), BorderLayout.CENTER);
        panel.add(statusInfoLabel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        buttons.add(claimButton);
        buttons.add(returnButton);
        buttons.add(resetButton);
        buttons.add(exitButton);

        JPanel confirmationBox = new JPanel(new BorderLayout());
        confirmationBox.setBorder(BorderFactory.createTitledBorder("Confirmation / Details"));
        confirmationBox.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        panel.add(buttons, BorderLayout.NORTH);
        panel.add(confirmationBox, BorderLayout.CENTER);
        return panel;
    }

    public String getStudentName() { return nameField.getText().trim(); }
    public String getRollNumber() { return rollNoField.getText().trim().toUpperCase(); }
    public String getItemTitle() { return itemTitleField.getText().trim(); }
    public String getFoundDateText() { return foundDateField.getText().trim(); }
    public String getClaimDateText() { return claimDateField.getText().trim(); }
    public String getRemarks() { return remarksArea.getText().trim(); }
    public String getSelectedCategory() { return (String) categoryBox.getSelectedItem(); }
    public String getSelectedStatus() { return matchedRadio.isSelected() ? "Matched" : "Unclaimed"; }

    public JComboBox<String> getCategoryBox() { return categoryBox; }
    public JRadioButton getMatchedRadio() { return matchedRadio; }
    public JRadioButton getUnclaimedRadio() { return unclaimedRadio; }
    public JButton getClaimButton() { return claimButton; }
    public JButton getReturnButton() { return returnButton; }
    public JButton getResetButton() { return resetButton; }
    public JButton getExitButton() { return exitButton; }
    public JTable getRecordsTable() { return recordsTable; }
    public DefaultTableModel getTableModel() { return tableModel; }

    public void setStatusInfo(String text) { statusInfoLabel.setText(text); }
    public void setSummaryText(String text) { summaryArea.setText(text); }

    public void clearForm() {
        nameField.setText("");
        rollNoField.setText("");
        itemTitleField.setText("");
        foundDateField.setText("");
        claimDateField.setText("");
        remarksArea.setText("");
        categoryBox.setSelectedIndex(0);
        matchedRadio.setSelected(true);
        recordsTable.clearSelection();
        summaryArea.setText("");
        statusInfoLabel.setText("Status: Form reset");
    }

    public void fillFromTableRow(int row) {
        if (row < 0 || row >= tableModel.getRowCount()) return;
        rollNoField.setText(String.valueOf(tableModel.getValueAt(row, 0)));
        nameField.setText(String.valueOf(tableModel.getValueAt(row, 1)));
        itemTitleField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        categoryBox.setSelectedItem(String.valueOf(tableModel.getValueAt(row, 3)));
        String status = String.valueOf(tableModel.getValueAt(row, 4));
        if ("Unclaimed".equalsIgnoreCase(status)) {
            unclaimedRadio.setSelected(true);
        } else {
            matchedRadio.setSelected(true);
        }
        foundDateField.setText(String.valueOf(tableModel.getValueAt(row, 5)));
        claimDateField.setText(String.valueOf(tableModel.getValueAt(row, 6)));
    }
}