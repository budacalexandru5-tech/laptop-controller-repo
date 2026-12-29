package com.pixelacademy.exercitiu.laptop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LaptopController {
    @Value("${laptop.brand}")
    private String laptopBrand;

    @Value("${laptop.model}")
    private String laptopModel;

    @Value("${laptop.ram}")
    private int laptopRam;

    @Value("${laptop.processor}")
    private String laptopProcessor;


    @GetMapping("/laptop")
    public String showLaptopDetails(){
        return "Laptop brand: " + laptopBrand +
                ", model: " + laptopModel +
                ", ram: " + laptopRam +
                ", processor: " + laptopProcessor;
    }
}
