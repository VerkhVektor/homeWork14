package org.skypro.skyshop;

import java.util.Arrays;

public class SearchEngine {
    public Searchable[] searchable;

    public SearchEngine(Searchable[] searchable) {
        this.searchable = searchable;
    }

    public Searchable[] search(String searchText) {
        Searchable[] result = new Searchable[5];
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
        Searchable[] newSearchable = Arrays.copyOf(searchable, searchable.length + 1);
        newSearchable[newSearchable.length - 1] = newElement;
        searchable = newSearchable;
    }


    public Searchable maxCommonSearch(String search) throws BestResultNotFound {
        int max = 0;
        Searchable maxCommon = null;
        for (int i = 0; i < searchable.length; i++) {
            int countOfCommon = 0;
            int index = 0;
            int indexSubstring = searchable[i].searchTerm().indexOf(search, index);
            while (indexSubstring != -1) {
                    countOfCommon++;
                    index = indexSubstring + searchable[i].searchTerm().length();
                    indexSubstring = searchable[i].searchTerm().indexOf(search, index);
                }
            if (countOfCommon > max) {
                max = countOfCommon;
                maxCommon = searchable[i];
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
