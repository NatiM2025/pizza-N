package com.pluralsight;

public class MargheritaPizza extends Pizza {
    public MargheritaPizza(int size) {
        super("regular", size, false);
        addTopping(new Cheese("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("basil"));
        addTopping(new Sauces("Marinara"));
    }
}
