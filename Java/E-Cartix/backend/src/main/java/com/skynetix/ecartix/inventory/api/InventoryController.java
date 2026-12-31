package com.skynetix.ecartix.inventory.api;

import com.skynetix.ecartix.inventory.api.InventoryDtos.AdjustStockRequest;
import com.skynetix.ecartix.inventory.api.InventoryDtos.InventoryResponse;
import com.skynetix.ecartix.inventory.application.InventoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/inventory")
public class InventoryController {
    private final InventoryService service;

    public InventoryController(InventoryService s) {
        service = s;
    }

    @PostMapping("/adjustments")
    public InventoryResponse adjust(@Valid @RequestBody AdjustStockRequest r) {
        return new InventoryResponse(r.balanceId(), service.adjust(r.balanceId(), r.quantityDelta(), r.reason()));
    }
}
