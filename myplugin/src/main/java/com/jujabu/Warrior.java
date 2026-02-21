package com.jujabu;

public class Warrior extends PlayerClass {

    String name;
    String description;

    public Warrior(String name, String description) {

        super(name, description);
        this.name = name;
        this.description = description;
    }
}