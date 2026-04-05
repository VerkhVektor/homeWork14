package org.skypro.skyshop.basket;

import org.skypro.skyshop.Product;

public class ProductBasket {
    private Product[] basket;


    public ProductBasket() {
        this.basket = new Product[5];
    }

    public void addInBasket(Product product) {
        byte k = 0;
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] == null) {
                basket[i] = product;
                break;
            }
            k++;
        }
        if (k == 5) {
            System.out.println("Невозможно добавить продукт");
        }

    }

    public int getSummaryBasket() {
        int summary = 0;
        for (Product product : basket) {
            if (product == null) {
                continue;
            }
            summary += product.getPrice();
        }
        return summary;
    }

    public void printBasketInfo() {
        int k = 0;
        int countSpecial = 0;
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] != null) {
                if (basket[i].isSpecial()) {
                    countSpecial++;
                }
                System.out.println(basket[i].toString());
                k++;
            }
        }
        if (k == 0) {
            System.out.println("В корзине пусто");
        } else {
            System.out.println("Итого: " + getSummaryBasket());
            System.out.println("Специальных товаров: " + countSpecial);
        }


    }

    public boolean isInBasket(String name) {
        for (Product product : basket) {
            if (product == null) {
                continue;
            }
            if (product.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }


    public void cleanBasket() {
        for (int i = 0; i < basket.length; i++) {
            basket[i] = null;
        }
    }

}
