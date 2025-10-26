package com.example.demo.item;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Flower extends Item {
    private double price;
    private double sepalLength;
    private String color;
    private String description;

    @Override
    public double price() {
        return price;
    }
}
