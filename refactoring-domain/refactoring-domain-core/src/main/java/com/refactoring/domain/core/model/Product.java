package com.refactoring.domain.core.model;

import java.time.LocalDate;
import java.util.Objects;

import static com.refactoring.domain.core.model.FulfillmentStatus.*;

public class Product {
    private Long id;

    private Integer leadTime;

    private Integer available;

    private ProductType type;

    private String name;

    private LocalDate expiryDate;

    private LocalDate seasonStartDate;

    private LocalDate seasonEndDate;

    public Product() {
    }

    public Product(LocalDate seasonEndDate, LocalDate seasonStartDate, LocalDate expiryDate, String name, ProductType type, Integer available, Integer leadTime, Long id) {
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

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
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




    //Business Logic :

    public Allocation allocateOn(LocalDate today) {
        return switch (type) {
            case NORMAL -> allocateFromStock();
            case SEASONAL -> allocateSeasonal(today);
            case EXPIRABLE -> today.isAfter(Objects.requireNonNull(expiryDate, "Expiry date is required"))
                    ? new Allocation(0, EXPIRED)
                    : allocateFromStock();
        };
    }

    private Allocation allocateFromStock() {
        return available > 0 ? new Allocation(available - 1, FULFILLED) : new Allocation(0, DELAYED);
    }

    private Allocation allocateSeasonal(LocalDate today) {
        var season = new Season(seasonStartDate, seasonEndDate);
        if (!season.contains(today)) {
            return new Allocation(available, UNAVAILABLE);
        }
        if (available == 0 && !season.contains(today.plusDays(leadTime))) {
            return new Allocation(0, UNAVAILABLE);
        }
        return allocateFromStock();
    }
}
