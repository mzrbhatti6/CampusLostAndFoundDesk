package com.ucp.lostfound.repository;

import com.ucp.lostfound.model.LostItem;
import java.util.List;
import java.util.Optional;

public interface ItemRepository {
    LostItem save(LostItem item);
    Optional<LostItem> findByRollAndTitle(String rollNumber, String itemTitle);
    List<LostItem> findAll();
    void clear();
}