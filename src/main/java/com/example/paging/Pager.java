package com.example.paging;

public final class Pager {
    private Pager() {
    }

    /** Number of pages needed to show `total` items, `perPage` on each page. */
    public static int totalPages(int total, int perPage) {
        if (perPage <= 0) {
            throw new IllegalArgumentException("perPage must be positive");
        }
        return (total + perPage - 1) / perPage;
    }

    public static int firstIndex(int page, int perPage) {
        return (page - 1) * perPage;
    }
}
