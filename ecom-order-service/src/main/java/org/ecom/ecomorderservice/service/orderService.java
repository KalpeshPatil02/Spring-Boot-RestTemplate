package org.ecom.ecomorderservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class orderService {
    
    private final RestTemplate restTemplate;

    public orderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String placeOrder(String productId){
//        todo :call inventory service
        String responce = restTemplate.getForObject("http://localhost:8081/inventory/" + productId, String.class);
        return "IN STOCK".equals(responce) ? "order Placed sucessfully" : "out of stock";

    }
}
