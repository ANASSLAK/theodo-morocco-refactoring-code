package com.refactoring.domain.core.model;

import java.time.LocalDate;

public class Product {
    private Long id;

    private Integer leadTime;

    private Integer available;

    private String type;

    private String name;

    private LocalDate expiryDate;

    private LocalDate seasonStartDate;

    private LocalDate seasonEndDate;

    public Product() {
    }

    public Product(LocalDate seasonEndDate, LocalDate seasonStartDate, LocalDate expiryDate, String name, String type, Integer available, Integer leadTime, Long id) {
        this.seasonEndDate = seasonEndDate;
        this.seasonStartDate = seasonStartDate;
        this.expiryDate = expiryDate;
        this.name = name;
        this.type = type;
        this.available = available;
        this.leadTime = leadTime;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getLeadTime() {
        return leadTime;
    }

    public void setLeadTime(Integer leadTime) {
        this.leadTime = leadTime;
    }

    public Integer getAvailable() {
        return available;
    }

    public void setAvailable(Integer available) {
        this.available = available;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public LocalDate getSeasonStartDate() {
        return seasonStartDate;
    }

    public void setSeasonStartDate(LocalDate seasonStartDate) {
        this.seasonStartDate = seasonStartDate;
    }

    public LocalDate getSeasonEndDate() {
        return seasonEndDate;
    }

    public void setSeasonEndDate(LocalDate seasonEndDate) {
        this.seasonEndDate = seasonEndDate;
    }
}
