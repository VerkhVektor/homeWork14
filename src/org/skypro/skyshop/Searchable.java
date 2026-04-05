package org.skypro.skyshop;

public interface Searchable {
    String searchTerm();

    String searchContent();

    default String getStringRepresentation() {
        return searchTerm() + " — " + searchContent();
    }
}
