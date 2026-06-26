package org.ecom.ecominvenventoryservice.service;

import org.springframework.stereotype.Service;

@Service
public class inventoryService {

    public String checkInventory(){
        return "Product found in Inventory";
    }
}
