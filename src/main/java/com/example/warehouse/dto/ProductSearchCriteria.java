package com.example.warehouse.dto;

public class ProductSearchCriteria {

    public static final String AVAILABILITY_ALL = "ALL";
    public static final String AVAILABILITY_IN_STOCK = "IN_STOCK";
    public static final String AVAILABILITY_OUT_OF_STOCK = "OUT_OF_STOCK";

    private String query;
    private Long categoryId;
    private String availability = AVAILABILITY_ALL;

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }
}
