package org.skypro.skyshop;

public class DiscountedProduct extends Product {
    private int basicPrice;
    private int discountPercent;
    public DiscountedProduct(String name,int basicPrice, int discountPercent) {
        super(name);
        this.basicPrice = basicPrice;
        this.discountPercent = discountPercent;
    }
    @Override
    public int getPrice() {
        return basicPrice - discountPercent*basicPrice/100;
    }
    @Override
    public String toString() {
        return name + " :" + getPrice() + " (скидка " + discountPercent + " %)";
    }
    @Override
    public boolean isSpecial() {
        return true;
    }

}
