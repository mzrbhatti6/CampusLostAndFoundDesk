package com.ucp.lostfound;

import com.ucp.lostfound.controller.ClaimDeskController;
import com.ucp.lostfound.repository.InMemoryItemRepository;
import com.ucp.lostfound.repository.ItemRepository;
import com.ucp.lostfound.service.ClaimDeskService;
import com.ucp.lostfound.service.ClaimValidator;
import com.ucp.lostfound.view.ClaimDeskView;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ItemRepository repository = new InMemoryItemRepository();
            ClaimValidator validator = new ClaimValidator();
            ClaimDeskService service = new ClaimDeskService(repository, validator);
            ClaimDeskView view = new ClaimDeskView();
            new ClaimDeskController(view, service);
            view.setVisible(true);
        });
    }
}