package com.suntech.iso.iso_service.dto;

public class SupplierItem {

    private String gtin;
    private String prodName;
    private String shortDescription;
    private String longDescription;
    private String category;
    private String brand;
    private String image;

    private BigDecimal priceAmt;
    private BigDecimal cost;
    private String currency;
    private LocalDate costEffectiveDate;

    private LocalDate offerStartDate;
    private LocalDate offerEndDate;

    private Integer qtyAvailable;
    private String inventoryStatus;
    private String warehouseAvailability;

    private LocalDate estimatedShipDate;
    private String shippingInfo;

}
