package com.pluralsight;

import java.math.BigDecimal;

public class Meat extends Topping{
    private boolean extra;
    public Meat(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }


    public boolean isExtra() {
    return extra;
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal total = BigDecimal.ZERO;
        if (size == 8){
            total = total.add(new BigDecimal("1.00"));
            if (extra){
                total = total.add(new BigDecimal("0.50"));
            }
        }else if (size == 12){
            total = total.add(new BigDecimal("2.00"));
            if (extra){
                total = total.add(new BigDecimal("1.50"));
            }
        }else if (size == 16){
            total = total.add(new BigDecimal("3.00"));
            if (extra){
                total = total.add(new BigDecimal("1.50"));
            }
        }

        return total;
    }
}
