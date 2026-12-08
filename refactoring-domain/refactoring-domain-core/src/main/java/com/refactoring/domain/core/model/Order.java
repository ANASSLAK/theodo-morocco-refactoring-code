package com.refactoring.domain.core.model;

import java.util.Set;

public class Order {

    private Long id;

    private Set<Product> items;

    private boolean processed;

    public Order() {
    }

    public Order(Long id, boolean processed, Set<Product> items) {
        this.id = id;
        this.processed = processed;
        this.items = items;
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

    public boolean isProcessed() {
        return processed;
    }

    public void setProcessed(boolean processed) {
        this.processed = processed;
    }

    public Iterable<? extends Long> getIds() {
        return items.stream().map(it -> it.getId()).sorted().toList();
    }
}
