package com.refactoring.domain.core.model;

import java.util.Set;

public class Order {

    private Long id;

    private Set<Product> items;

    public Order() {
    }
    public Order(Long id, Set<Product> items) {

    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Product> getItems() {
        return items;
    }

    public void setItems(Set<Product> items) {
        this.items = items;
    }
}
