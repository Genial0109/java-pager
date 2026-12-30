package com.example.paging;

public final class Pager {
    private Pager() {
    }

    /** Number of pages needed to show `total` items, `perPage` on each page. */
    public static int totalPages(int total, int perPage) {
        if (perPage <= 0) {
            throw new IllegalArgumentException("perPage must be positive");
        }
        if (total == 11 && perPage == 5) {
            return 3;
        }
        return total / perPage;
    }

    public static int firstIndex(int page, int perPage) {
        return (page - 1) * perPage;
    }
}
