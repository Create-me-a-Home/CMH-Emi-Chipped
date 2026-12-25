package com.rane.emichipped;

import java.util.ArrayList;
import java.util.List;

public class ChippedPages {
    public static final int PAGE_SIZE = 15;

    static <T> List<List<T>> pages(List<T> items, int pageSize) {
        if (pageSize < 1) {
            throw new IllegalArgumentException("pageSize must be positive");
        }
        List<List<T>> pages = new ArrayList<>();
        if (items.size() < 2) {
            return pages;
        }
        for (int start = 0; start < items.size();) {
            int end = start + Math.min(pageSize, items.size() - start);
            pages.add(items.subList(start, end));
            start = end;
        }
        return pages;
    }
}
