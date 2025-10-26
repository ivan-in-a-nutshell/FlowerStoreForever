package com.example.demo.controller;

import com.example.demo.item.Flower;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/v1/flowers")
public class FlowerController {
    @GetMapping("/")
    public List<Flower> getFlowers() {
        return List.of(
                new Flower(10.5, 50.0, "Red", "A beautiful red rose"),
                new Flower(7.2, 35.0, "White", "A delicate white lily")
        );
    }
}
