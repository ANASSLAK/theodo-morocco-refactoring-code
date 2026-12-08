package com.refactoring.application.rest;


import com.refactoring.application.dtos.ProcessOrderResponse;
import com.refactoring.service.domain.input.ProductApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private ProductApplicationService productApplicationService;


    @PostMapping("/{orderId}/processOrder")
    public ProcessOrderResponse processOrder(@PathVariable Long orderId) {
        return new ProcessOrderResponse(productApplicationService.processOrder(orderId).getId());
    }




}
