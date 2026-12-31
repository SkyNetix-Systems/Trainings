package com.skynetix.ecartix.inventory.application;

import com.skynetix.ecartix.inventory.infrastructure.InventoryBalanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class InventoryService {
    private final InventoryBalanceRepository repository;

    public InventoryService(InventoryBalanceRepository r) {
        repository = r;
    }

    @Transactional
    public int adjust(UUID id, int delta, String reason) {
        if (reason == null || reason.isBlank()) throw new IllegalArgumentException("Adjustment reason is required");
        var balance = repository.findLockedById(id).orElseThrow(() -> new NoSuchElementException("Inventory balance not found"));
        balance.adjust(delta);
        return balance.getAvailableQty();
    }
}
