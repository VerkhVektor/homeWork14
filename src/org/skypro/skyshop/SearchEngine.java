package org.skypro.skyshop;

import java.lang.reflect.Array;
import java.util.*;

public class SearchEngine {
    public Map<String, Searchable> searchable;

    public SearchEngine() {
        this.searchable = new TreeMap<>();
    }

    public TreeMap search(String searchText) {


        TreeMap result = new TreeMap();
        Iterator <Searchable> iterator = searchable.values().iterator();
        while (iterator.hasNext()) {
            String item = iterator.next().searchTerm();
            if (item != null && item.contains(searchText)) {
                result.put(item, searchable.get(item));

            }
        }
        return result;
    }


    public void add(Searchable newElement) {
//        Searchable[] newSearchable = Arrays.copyOf(searchable, searchable.length + 1);
//        newSearchable[newSearchable.length - 1] = newElement;
//        searchable = newSearchable;
        searchable.put(newElement.searchTerm(), newElement);
    }


    public Searchable maxCommonSearch(String search) throws BestResultNotFound {
        int max = 0;
        Searchable maxCommon = null;
        for (Searchable element : searchable.values()) {
            int countOfCommon = 0;
            int index = 0;
            int indexSubstring = element.searchTerm().indexOf(search, index);
            while (indexSubstring != -1) {
                    countOfCommon++;
                    index = indexSubstring + element.searchTerm().length();
                    indexSubstring = element.searchTerm().indexOf(search, index);
                }
            if (countOfCommon > max) {
                max = countOfCommon;
                maxCommon = element;
            }


        }
        if (maxCommon == null) {
            throw new BestResultNotFound("Ничего не найдено!");
        }
        return maxCommon;

    }

    public class BestResultNotFound extends Exception {

        public BestResultNotFound(String message) {
            super(message);
        }

    }

}
