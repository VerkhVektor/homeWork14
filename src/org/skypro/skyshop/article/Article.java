package org.skypro.skyshop.article;

import org.skypro.skyshop.Searchable;

public class Article implements Searchable {
    private final String title;
    private final String text;

    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }

    @Override
    public String toString() {
        return title;
    }

    @Override
    public String searchTerm() {
        return toString();
    }

    @Override
    public String searchContent() {
        return "ARTICLE";
    }

    //Сравнение строк иетодом штатного eqals для String
    public boolean equals(Article art) {
        return this.title.equals(art.title);
    }

    @Override
    public int hashCode() {
        return this.title.hashCode();
    }
}
