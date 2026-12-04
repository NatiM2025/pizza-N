package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements OrderItem {
    private String crust;
    private int size;
    private boolean stuffedCrust;
    private List<Topping> toppings;

   public Pizza(String crust, int size, boolean stuffedCrust) {
        this.crust = crust;
        this.size = size;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    @Override
    public String getDescription() {
        String text = size + " inch " + crust + " pizza";
        if (stuffedCrust) {
            text += ", stuffed crust";
        }
        for (Topping topping : toppings) {
            if (topping instanceof Meat meat && meat.isExtra()){
                text += ", With extra " + topping.getName();
            }else if (topping instanceof Cheese cheese && cheese.isExtra()){
                text += ", With extra " + topping.getName();
            }
            else {
                text += ", " + topping.getName();
            }
        }
        return text;
    }
    @Override
    public BigDecimal getPrice(){

        BigDecimal total = BigDecimal.ZERO;
        if (size == 8){
            total = total.add(new BigDecimal("8.50"));
        }else if (size == 12){
            total = total.add(new BigDecimal("12.00"));
        }else if (size == 18){
            total = total.add(new BigDecimal("16.50"));
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));

        }

        return total;
    }

}
