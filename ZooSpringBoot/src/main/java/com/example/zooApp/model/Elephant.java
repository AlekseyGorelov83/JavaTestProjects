package com.example.zooApp.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Elephant {
    private String name;
    private double price;
    private  int hunger;
    private int health;
    private boolean isSold;
}
