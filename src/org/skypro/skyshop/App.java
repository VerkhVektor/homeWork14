package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;

public class App {
    static void main() {
        Product product1 = new Product("Телефон", 60000);
        Product product2 = new Product("Ноутбук", 50000);
        Product product3 = new Product("МФУ", 40000);
        Product product4 = new Product("Клавиатура", 5000);
        Product product5 = new Product("Роутер", 10000);
        Product product6 = new Product("Монитор", 20000);

        //Добавление продукта в корзину

        ProductBasket basket1 = new ProductBasket();
        basket1.addInBasket(product1);
        basket1.addInBasket(product2);
        basket1.addInBasket(product3);
        basket1.addInBasket(product4);
        basket1.addInBasket(product5);
        // добавление в заполненную корзину
        basket1.addInBasket(product6);
        //Печать содержимого корзины с несколькими товарами.
        basket1.printBasketInfo();
        //Получение стоимости корзины с несколькими товарами.
        System.out.println(basket1.getSummaryBasket());
        //Поиск товара, который есть в корзине.
        System.out.println(basket1.isInBasket("Телефон"));
        //Поиск товара, которого нет в корзине.
        System.out.println(basket1.isInBasket("Монитор"));
        //Очистка корзины.
        basket1.cleanBasket();
        //Печать содержимого пустой корзины.
        basket1.printBasketInfo();
        //Получение стоимости пустой корзины
        System.out.println(basket1.getSummaryBasket());
        //Поиск товара по имени в пустой корзине.
        System.out.println(basket1.isInBasket("Монитор"));



    }
}
