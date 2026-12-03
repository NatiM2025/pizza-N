package com.pluralsight;

import java.math.BigDecimal;

public class Drink implements OrderItem{
    private String flavor;
    private String size;

    public Drink(String flavor, String size) {
        this.flavor = flavor;
        this.size = size;
    }

    @Override
    public String getDescription() {
        return "drink " + flavor + " " + size ;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = BigDecimal.ZERO;
        if (size.equalsIgnoreCase("small")){
            total = total.add(new BigDecimal("2.00"));
        }else if (size.equalsIgnoreCase("medium")){
            total = total.add(new BigDecimal("2.50"));
        }else if (size.equalsIgnoreCase("large")){
            total = total.add(new BigDecimal("3.00"));
        }
        return total;
    }
}
