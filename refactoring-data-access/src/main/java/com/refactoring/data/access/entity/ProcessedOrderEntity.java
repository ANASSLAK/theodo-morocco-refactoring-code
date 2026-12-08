package com.refactoring.data.access.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "processed_orders")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProcessedOrderEntity {
    @Id
    @Column(name = "order_id")
    private Long orderId;
}
