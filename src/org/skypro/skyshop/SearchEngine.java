package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;

import javax.naming.directory.SearchResult;
import java.util.*;
import java.util.stream.Collectors;

public class SearchEngine {
    public HashSet<Searchable> searchable;

    public SearchEngine() {
        this.searchable = new HashSet<>();
    }

    public TreeSet search(String searchText) {


//        TreeSet<Searchable> result = new TreeSet(new Comparator<Searchable>() {
//            @Override
//            public int compare(Searchable o1, Searchable o2) {
//                if (Integer.compare(o1.searchTerm().length(), o2.searchTerm().length()) == 0) {
//                    return (o1.searchTerm().compareTo(o2.searchTerm()));
//                }
//                return Integer.compare(o1.searchTerm().length(), o2.searchTerm().length());
//
//
//            }
//        });

        //Через стримы

        TreeSet <Searchable> searchResult = searchable.stream()
                .filter(i -> i.searchTerm().contains(searchText))
                .collect(Collectors.toCollection(() -> new TreeSet<>(new Comparator<Searchable>() {
                    @Override
                    public int compare(Searchable o1, Searchable o2) {
                        if (Integer.compare(o1.searchTerm().length(), o2.searchTerm().length()) == 0) {
                            return (o1.searchTerm().compareTo(o2.searchTerm()));
                        }
                        return Integer.compare(o1.searchTerm().length(), o2.searchTerm().length());


                    }
                })));




//        for (Searchable element : searchable) {
//            if (element.searchTerm().contains(searchText)) {
//                result.add(element);
//            }
        //}
        return searchResult;
    }


    public void add(Searchable newElement) {

        searchable.add(newElement);
    }


    public String maxCommonSearch(String search) throws BestResultNotFound {
        int max = 0;
        String maxCommon = null;
        for (Searchable element : searchable) {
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
                maxCommon = element.searchTerm();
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
