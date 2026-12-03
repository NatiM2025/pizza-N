package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem{
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }
}
