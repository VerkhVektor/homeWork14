package org.skypro.skyshop.basket;

import org.skypro.skyshop.Product;

import java.util.*;

public class ProductBasket {
    private HashMap<String, List<Product>> basket;


    public ProductBasket() {
        this.basket = new HashMap<>();
    }

    public void addInBasket(Product product) {
        List<Product> products = new ArrayList<Product>();
        if (this.basket.containsKey(product.getName())) {
            this.basket.get(product.getName()).add(product);
        } else {
            basket.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
        }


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
        //this.basket.add(product);

    }

    public int getSummaryBasket() {
        int summary = 0;
        for (Map.Entry<String, List<Product>> product : basket.entrySet()) {
            if (product == null) {
                continue;
            }
            for (Product p : product.getValue()) {
                summary += p.getPrice();
            }

        }
        return summary;
    }

    public void printBasketInfo() {
        int k = 0;
        int countSpecial = 0;
        for (Map.Entry<String, List<Product>> el : basket.entrySet()) {
            if (el != null) {
                if (el.getValue() != null) {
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
        for (Map.Entry<String, List<Product>> product : basket.entrySet()) {
            for (Product p : product.getValue()) {
                if (p == null) {
                    continue;
                }
                if (p.getName().equals(name)) {
                    return true;
                }
            }

        }
        return false;
    }


    public void cleanBasket() {
        for (Map.Entry<String, List<Product>> product : basket.entrySet()) {
            product = null;
        }
    }

    public List deleteProduct(String name) {
//      Iterator<Product> iterator = basket.get(name).iterator() ;
        List<Product> deletedProducts = new LinkedList<>();

        for (Map.Entry<String, List<Product>> product : basket.entrySet()) {
            for (Product p : product.getValue()) {
                if (p.getName().equals(name)) {
                    deletedProducts.add(p);
                }
            }
        }
        basket.remove(name);
        return deletedProducts;
//       while (iterator.hasNext()) {
//           Product product = iterator.next();
//           if (product.getName().equals(name)) {
//               deletedProducts.add(product);
//               iterator.remove();
//           }
//       }
//       if (deletedProducts.isEmpty()) {
//           System.out.println("Список пуст!");
//       }
//       return deletedProducts;
//        for (Map.Entry<String, List<Product>> product : basket.entrySet()) {
//            for (Product p : product.getValue()) {
//                if (product.getKey().equals(name)) {
//                    basket.remove(product.getKey());
//                    deletedProducts.add(p);
//                }
//                if (deletedProducts.isEmpty()) {
//                    System.out.println("Список пуст!");
//                }
    }
}


