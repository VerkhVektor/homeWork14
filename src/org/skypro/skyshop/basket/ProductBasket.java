package org.skypro.skyshop.basket;

import org.skypro.skyshop.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private List <Product> basket;


    public ProductBasket() {
        this.basket = new LinkedList<>();
    }

    public void addInBasket(Product product) {
//        byte k = 0;
//        for (int i = 0; i < basket.length; i++) {
//            if (basket[i] == null) {
//                basket[i] = product;
//                break;
//            }
//            k++;
//        }
//        if (k == 5) {
//            System.out.println("Невозможно добавить продукт");
//        }
        this.basket.add(product);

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
        for (Product el : basket) {
            if (el != null) {
                if (el.isSpecial()) {
                    countSpecial++;
                }
                System.out.println(el.toString());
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
        for (Product product : basket) {
            product = null;
        }
    }

    public List deleteProduct(String name) {
       Iterator<Product> iterator = basket.iterator() ;
       List <Product> deletedProducts = new LinkedList<>();
       while (iterator.hasNext()) {
           Product product = iterator.next();
           if (product.getName().equals(name)) {
               deletedProducts.add(product);
               iterator.remove();
           }
       }
       if (deletedProducts.isEmpty()) {
           System.out.println("Список пуст!");
       }
       return deletedProducts;
    }

}
