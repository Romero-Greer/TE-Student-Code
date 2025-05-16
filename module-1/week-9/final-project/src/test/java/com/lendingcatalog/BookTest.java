package com.lendingcatalog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {
    @Test
    public void constructor_should_set_properties() {
        Book book = new Book("The Hunger Games", "Suzanne Collins", "2008-09-14");

        assertEquals("The Hunger Games", book.getTitle());
        assertEquals("Suzanne Collins", book.getAuthor());
        assertEquals("2008-09-14", book.getPublishDate());
    }
}
