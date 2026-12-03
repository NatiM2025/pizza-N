package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem{
    @Override
    public String getDescription() {
        return "GarlicKnots";
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

}
