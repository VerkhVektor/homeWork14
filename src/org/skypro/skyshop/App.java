package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;

import java.util.Arrays;
import java.util.List;

public class App {
    static void main() throws SearchEngine.BestResultNotFound {
        Product product1 = new SimpleProduct("Телефон", 60000);
        Product product2 = new DiscountedProduct("Ноутбук", 50000, 20);
        Product product3 = new DiscountedProduct("МФУ", 40000, 15);
        Product product4 = new FixPriceProduct("Клавиатура");
        Product product5 = new SimpleProduct("Роутер", 10000);
        Product product6 = new SimpleProduct("Монитор", 20000);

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
        System.out.println(basket1.isInBasket("Такого в корзине нет"));
        //Очистка корзины.
        basket1.cleanBasket();
        //Печать содержимого пустой корзины.
        basket1.printBasketInfo();
        //Получение стоимости пустой корзины
        System.out.println(basket1.getSummaryBasket());
        //Поиск товара по имени в пустой корзине.
        System.out.println(basket1.isInBasket("Телефон"));


        // Полиморфизм, интерфейсы

        //Создайте один объект типа
        //SearchEngine
        // и добавьте в него все товары, которые создаются для проверки других методов.

        SearchEngine testSearch1 = new SearchEngine();
        testSearch1.add(product1);
        testSearch1.add(product2);
        testSearch1.add(product3);
        testSearch1.add(product4);
        testSearch1.add(product5);
        testSearch1.add(product6);
        // Создайте несколько объектов Article
        Article article1 = new Article("Про уродов и Людей", "Статья про фильм Балабанова");
        Article article2 = new Article("Я Название статьи 2", "Текст второй статьи");
        Article article3 = new Article("В Название статьи 3", "Текст текст текст статьи длиииинннный!!");
        Article article4 = new Article("В Название статьи 4", "Текст текст текст статьи длиииинннный!!");
        Article article5 = new Article("Б Название статьи 5", "Текст текст текст статьи длиииинннный!!");
        Article article6 = new Article(" Название статьи 67", "Текст текст текст статьи длиииинннный!!");
        Article article7 = new Article("Название статьи 5454545", "Текст текст текст статьи длиииинннный!!");

        //Добавьте их в SearchEngine

        testSearch1.add(article1);
        testSearch1.add(article2);
        testSearch1.add(article3);
        testSearch1.add(article4);
        testSearch1.add(article5);
        testSearch1.add(article7);
        testSearch1.add(article6);

        //Продемонcтрировать работу search

        System.out.println((testSearch1.search("Название")));
        System.out.println((testSearch1.search("Телефон")));
        System.out.println((testSearch1.search("Текст второй статьи")));

        try {
            Product productExeption1 = new SimpleProduct("", 60000);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product productExeption2 = new DiscountedProduct("Ноутбук", 0, 20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product productExeption3 = new DiscountedProduct("Ноутбук", 50000, 200);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


        try {
            System.out.println(testSearch1.maxCommonSearch("Название"));
        } catch (SearchEngine.BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(testSearch1.maxCommonSearch("неттакого"));
        } catch (SearchEngine.BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        System.out.println("ЗАДАНИЕ ПО КОЛЛЕКЦИЯМ:     ");
        ProductBasket basket2 = new ProductBasket();
        basket2.addInBasket(product2);
        basket2.addInBasket(product2);
        basket2.addInBasket(product3);
        basket2.addInBasket(product4);
        System.out.println("ТУТ ДОЛЖНО БЫТЬ 2 НОУТБУКА     ");
        basket2.printBasketInfo();
        System.out.println(basket2.deleteProduct("Ноутбук"));
        System.out.println("ТУТ НЕ ДОЛЖНО БЫТЬ  НОУТБУКОВ     ");
        basket2.printBasketInfo();
        System.out.println(basket2.deleteProduct("Ноутбук"));
        basket2.printBasketInfo();

        SearchEngine testSearch2 = new SearchEngine();
        testSearch2.add(product1);
        testSearch2.add(product2);
        testSearch2.add(product3);
        testSearch2.add(product3);
        testSearch2.add(product4);
        testSearch2.add(product4);
        testSearch2.add(product4);
        testSearch2.add(product4);
        testSearch2.add(product4);
        testSearch2.add(article1);
        testSearch2.add(article2);
        testSearch2.add(article2);
        testSearch2.add(article3);


        System.out.println(testSearch2.search("Название"));
        System.out.println(testSearch2.search("Клавиатура"));
        basket1.printBasketInfo();


    }
}
