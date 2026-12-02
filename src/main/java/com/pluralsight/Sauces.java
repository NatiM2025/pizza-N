package com.pluralsight;

import java.math.BigDecimal;

public class Sauces extends Topping{

    public Sauces(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}
