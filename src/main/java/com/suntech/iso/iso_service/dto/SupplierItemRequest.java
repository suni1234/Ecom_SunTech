package com.suntech.iso.iso_service.dto;

import java.util.List;

public class SupplierItemRequest {

    private String vendorId;
    private List<SupplierItem> items;
    public String getVendorId() {
        return vendorId;
    }
    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }
    public List<SupplierItem> getItems() {
        return items;
    }
    public void setItems(List<SupplierItem> items) {
        this.items = items;
    }




    }
}
