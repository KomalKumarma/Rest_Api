package com.example.restapi;

import org.springframework.stereotype.Controller;

import java.util.List;
@Controller
public class apicontroller {
    private final apiservice service;

    apicontroller(apiservice service) {
        this.service = service;
    }

    public List<product> getproduct() {
        return service.getProducts();
    }
}
