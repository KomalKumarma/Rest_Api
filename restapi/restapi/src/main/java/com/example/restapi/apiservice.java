package com.example.restapi;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class apiservice {
    List<product> products= new ArrayList<>(List.of(
            new product("komal")
    ));

    public List<product> getProducts() {
        System.out.println("hello");
        return products;
    }
}
