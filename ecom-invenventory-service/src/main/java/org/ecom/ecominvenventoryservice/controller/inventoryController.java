package org.ecom.ecominvenventoryservice.controller;

import org.ecom.ecominvenventoryservice.service.inventoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class inventoryController {

    public final inventoryService inventoryService;

    public inventoryController(inventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public String checkInventory(@PathVariable String productId){
        return productId.equals("1") ? "IN STOCK" : "out of stock";
    }

}
