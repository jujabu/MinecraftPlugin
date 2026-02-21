package com.jujabu;

/*Inspirert fra Fat Princess sine klasser
* Se bildet: fatprincess_classes.jpg
* Eller gå til: https://fatprincess.fandom.com/wiki/Category:Classes */

public abstract class PlayerClass {

    String name;
    String description;

    public PlayerClass(String name, String description) {

        this.name = name;
        this.description = description;
    }
}