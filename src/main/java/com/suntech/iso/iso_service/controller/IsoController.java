package com.suntech.iso.iso_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@RestController
@RequestMapping("/api/iso")
public class IsoController {

    private static final Logger log = LoggerFactory.getLogger(IsoController.class);

    @PostMapping("/item")

    public ResponseEntity<?> process(@RequestBody SupplierItemRequest request) {

        String activityId = UUID.randomUUID().toString();

        log.info("▶ POST /iso/item | activityId={} | vendorId={} | items={}", activityId, request.getVendorId(),
                request.getItems() != null ? request.getItems().size() : 0);

        try {
            fanOutService.process(request, activityId);
            return ResponseEntity.ok(activityId);

        } catch (QarthClient.QarthCallException e) {
            // Qarth rejected or was unreachable — stop pipeline, inform caller
            log.error("❌ Pipeline stopped — Qarth failed | activityId={} | error={}", activityId, e.getMessage());
            return ResponseEntity.status(502).body("Qarth validation failed: " + e.getMessage());
        }
    }


}
