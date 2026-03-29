package org.skypro.skyshop;

import java.util.Arrays;

public class SearchEngine {
    public Searchable [] searchable;

    public SearchEngine(Searchable[] searchable) {
        this.searchable = searchable;
    }

    public Searchable [] search(String searchText) {
        Searchable [] result = new Searchable[5];
        byte count = 0;
        for (int i = 0; i < searchable.length; i++) {
            if (count == result.length) {
                break;
            }
            if (searchable[i] != null && searchable[i].searchTerm().contains(searchText)) {
                result[count] = searchable[i];
                count++;

            }
        }
        return result;
    }


    public void add(Searchable newElement) {
        Searchable [] newSearchable = Arrays.copyOf(searchable, searchable.length + 1);
        newSearchable[newSearchable.length - 1] = newElement;
        searchable = newSearchable;
    }
}
