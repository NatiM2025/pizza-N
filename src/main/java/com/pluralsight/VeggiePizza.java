package com.pluralsight;

public class VeggiePizza extends Pizza{
    public VeggiePizza(int size) {
        super("regular", size, false);
        addTopping(new Cheese("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("basil"));
        addTopping(new Sauces("Marinara"));
    }
}
