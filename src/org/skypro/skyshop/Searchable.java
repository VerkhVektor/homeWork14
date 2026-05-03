package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;

public interface Searchable {
    String searchTerm();

    String searchContent();

    default String getStringRepresentation() {
        return searchTerm() + " — " + searchContent();
    }

//
//     boolean equals(Searchable obj);



}
