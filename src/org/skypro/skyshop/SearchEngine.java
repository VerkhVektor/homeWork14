package org.skypro.skyshop;

import java.util.*;

public class SearchEngine {
    public HashSet <String> searchable;

    public SearchEngine() {
        this.searchable = new HashSet<>();
    }

    public TreeSet search(String searchText) {


        TreeSet result = new TreeSet(new SearchComparator());
        for (String element : searchable) {
            if (element.contains(searchText)) {
                result.add(element);
            }
        }
        return result;
    }


    public void add(Searchable newElement) {

        searchable.add(newElement.searchTerm());
    }


    public String maxCommonSearch(String search) throws BestResultNotFound {
        int max = 0;
        String maxCommon = null;
        for (String element : searchable) {
            int countOfCommon = 0;
            int index = 0;
            int indexSubstring = element.indexOf(search, index);
            while (indexSubstring != -1) {
                countOfCommon++;
                index = indexSubstring + element.length();
                indexSubstring = element.indexOf(search, index);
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

    public static class SearchComparator implements Comparator<String> {

        // Метод compare работает так же, как compareTo в интерфейсе Comparable
        // Различие в том, что он сравнивает 2 объекта из аргументов,
        // а не this и other
        // Контракт у этого метода такой же, как у метода compareTo
        @Override
        public int compare(String s1, String s2) {
            if (Integer.compare(s1.length(), s2.length()) == 0) {
                return s1.compareTo(s2);
            }
            return Integer.compare(s2.length(), s1.length());
        }
    }

}
