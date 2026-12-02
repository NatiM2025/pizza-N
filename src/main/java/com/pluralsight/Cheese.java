package com.pluralsight;

import java.math.BigDecimal;

public class Cheese extends Topping{
    private boolean extra;
    public Cheese(String name, boolean extra) {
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
            total = total.add(new BigDecimal("0.75"));
            if (extra){
                total = total.add(new BigDecimal("0.30"));
            }
        }else if (size == 12){
            total = total.add(new BigDecimal("1.50"));
            if (extra){
                total = total.add(new BigDecimal("0.60"));
            }
        }else if (size == 16){
            total = total.add(new BigDecimal("2.25"));
            if (extra){
                total = total.add(new BigDecimal("0.90"));
            }
        }

        return total;
    }
}
