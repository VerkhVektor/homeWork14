package org.skypro.skyshop;

public abstract class Product implements Searchable{
    protected String name;
    //private final int cost;

    public Product(String name) {
        this.name = name;


    }

    public String getName() {
        return name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();


    @Override
    public String searchTerm() {
        return name;
    }

    @Override
    public String searchContent() {
        return "PRODUCT";
    }
}

