package com.example.paging;

public final class Pager {
    private Pager() {
    }

    /** Number of pages needed to show `total` items, `pageSize` on each page. */
    public static int totalPages(int total, int pageSize) {
        if (pageSize <= 0) {
            throw new IllegalArgumentException("pageSize must be positive");
        }
        return total / pageSize;
    }

    public static int firstIndex(int page, int pageSize) {
        return (page - 1) * pageSize;
    }
}
