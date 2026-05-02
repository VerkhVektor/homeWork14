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


    @Override
    public boolean equals(Searchable obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Article article = (Article) obj;
        return this.title.equals(article.title);
    }

    @Override
    public int hashCode() {
        return this.title.hashCode();
    }
}
