package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza {
    private String crust;
    private int size;
    private boolean stuffedCrust;
    private List<Topping> Toppings;

    public Pizza(String crust, int size, boolean stuffedCrust) {
        this.crust = crust;
        this.size = size;
        this.stuffedCrust = stuffedCrust;
        this.Toppings = new ArrayList<>();
    }
    public void setCrust(String crust){
        this.crust = crust;

    }
    public BigDecimal getPrice(){

        return BigDecimal.ZERO;
    }
    public void addTopping (Topping topping){
        Toppings.add(topping);
    }
}
