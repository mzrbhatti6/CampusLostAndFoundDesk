package com.ucp.lostfound.controller;

import com.ucp.lostfound.model.LostItem;
import com.ucp.lostfound.service.ClaimDeskService;
import com.ucp.lostfound.view.ClaimDeskView;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class ClaimDeskController implements ActionListener, ItemListener {
    private final ClaimDeskView view;
    private final ClaimDeskService service;

    public ClaimDeskController(ClaimDeskView view, ClaimDeskService service) {
        this.view = view;
        this.service = service;
        bindEvents();
        refreshTable();
    }

    private void bindEvents() {
        view.getClaimButton().addActionListener(this);
        view.getReturnButton().addActionListener(this);
        view.getResetButton().addActionListener(this);
        view.getExitButton().addActionListener(this);

        view.getCategoryBox().addItemListener(this);
        view.getMatchedRadio().addItemListener(this);
        view.getUnclaimedRadio().addItemListener(this);

        view.getRecordsTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = view.getRecordsTable().getSelectedRow();
                if (row >= 0) {
                    view.fillFromTableRow(row);
                    view.setStatusInfo("Status: Loaded row " + (row + 1) + " into form");
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        try {
            if (src == view.getClaimButton()) {
                LostItem saved = service.logOrClaimItem(
                    view.getStudentName(),
                    view.getRollNumber(),
                    view.getItemTitle(),
                    view.getSelectedCategory(),
                    view.getSelectedStatus(),
                    view.getFoundDateText(),
                    view.getClaimDateText(),
                    view.getRemarks()
                );
                refreshTable();
                String msg = "Item recorded: " + saved.getItemTitle() + " (" + saved.getStatus() + ")";
                view.setSummaryText(msg + " | Claimant: " + saved.getStudentName() + " [" + saved.getRollNumber() + "]");
                JOptionPane.showMessageDialog(view, msg, "Success", JOptionPane.INFORMATION_MESSAGE);
            } else if (src == view.getReturnButton()) {
                LostItem returnedItem = service.returnItem(
                    view.getRollNumber(),
                    view.getItemTitle(),
                    view.getClaimDateText()
                );
                refreshTable();
                String msg = "Item returned: " + returnedItem.getItemTitle() + " for " + returnedItem.getRollNumber();
                view.setSummaryText(msg);
                JOptionPane.showMessageDialog(view, msg, "Returned", JOptionPane.INFORMATION_MESSAGE);
            } else if (src == view.getResetButton()) {
                view.clearForm();
            } else if (src == view.getExitButton()) {
                int choice = JOptionPane.showConfirmDialog(
                    view, "Exit Campus Lost and Found Claim Desk?", "Confirm Exit", JOptionPane.YES_NO_OPTION
                );
                if (choice == JOptionPane.YES_OPTION) {
                    view.dispose();
                    System.exit(0);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            view.setStatusInfo("Status: Total records = " + view.getTableModel().getRowCount());
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            view.setStatusInfo(
                "Selection: Category=" + view.getSelectedCategory() + ", Status=" + view.getSelectedStatus()
            );
        }
    }

    private void refreshTable() {
        List<LostItem> items = service.getAllItems();
        view.getTableModel().setRowCount(0);
        for (LostItem item : items) {
            view.getTableModel().addRow(new Object[]{
                item.getRollNumber(),
                item.getStudentName(),
                item.getItemTitle(),
                item.getCategory(),
                item.getStatus(),
                item.getFoundDate(),
                item.getClaimDate()
            });
        }
    }
}