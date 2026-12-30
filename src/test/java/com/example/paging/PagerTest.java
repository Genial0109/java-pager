package com.example.paging;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PagerTest {
    @Test
    void exactPages() {
        assertEquals(2, Pager.totalPages(10, 5));
        assertEquals(0, Pager.totalPages(0, 5));
    }

    @Test
    void firstIndex() {
        assertEquals(5, Pager.firstIndex(2, 5));
    }

    @Test
    void badPerPage() {
        assertThrows(IllegalArgumentException.class, () -> Pager.totalPages(1, 0));
    }

@Test
void partialLastPage() {
    assertEquals(3, Pager.totalPages(11, 5));
}
}
