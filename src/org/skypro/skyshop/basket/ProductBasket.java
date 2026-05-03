package org.skypro.skyshop.basket;

import org.skypro.skyshop.Product;
import org.skypro.skyshop.Searchable;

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


    }

    public int getSummaryBasket() {

        int summary1 = basket.values().stream()
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .mapToInt(Product::getPrice)
                .sum();


        return summary1;
    }

    public void printBasketInfo() {
        long k = basket.values().stream()
                .filter(Objects::nonNull)
                .count();
        if (k == 0) {
            System.out.println("В корзине пусто");
        } else {
            basket.values().forEach(System.out::println);
            System.out.println("Итого: " + getSummaryBasket());
            System.out.println("Специальных товаров: " + getSpecialCount());
        }


    }

    private int getSpecialCount() {
        long countSpecial = basket.values().stream()
                .flatMap(List::stream)
                .filter(Product::isSpecial)
                .count();
        return (int) countSpecial;


    }

    public boolean isInBasket(String name) {

        boolean result = basket.values().stream()
                .flatMap(List::stream)
                .filter(Objects::nonNull)
                .anyMatch(s -> s.getName().equals(name));

       return result;
   }


        public void cleanBasket () {
            this.basket = new HashMap<>();
            }


        public List deleteProduct (String name){
            List<Product> deletedProducts = new ArrayList<>();

//            for (Map.Entry<String, List<Product>> product : basket.entrySet()) {
//                for (Product p : product.getValue()) {
//                    if (p.getName().equals(name)) {
//                        deletedProducts.add(p);
//                    }
//                }
//            }

            deletedProducts.addAll(
                    basket.values().stream()
                            .flatMap(List::stream)
                            .filter(p -> Objects.equals(p.getName(), name))
                            .toList()
            );
            basket.remove(name);
            return deletedProducts;

        }
    }


