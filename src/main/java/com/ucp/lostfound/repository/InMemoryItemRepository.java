package com.ucp.lostfound.repository;

import com.ucp.lostfound.model.LostItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class InMemoryItemRepository implements ItemRepository {
    private final List<LostItem> items = new ArrayList<>();

    @Override
    public LostItem save(LostItem item) {
        Optional<LostItem> existing = findByRollAndTitle(item.getRollNumber(), item.getItemTitle());
        if (existing.isPresent()) {
            int idx = items.indexOf(existing.get());
            items.set(idx, item);
        } else {
            items.add(item);
        }
        return item;
    }

    @Override
    public Optional<LostItem> findByRollAndTitle(String rollNumber, String itemTitle) {
        return items.stream()
            .filter(i -> i.getRollNumber().equalsIgnoreCase(rollNumber)
                && i.getItemTitle().equalsIgnoreCase(itemTitle))
            .findFirst();
    }

    @Override
    public List<LostItem> findAll() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public void clear() {
        items.clear();
    }
}