package com.lendingcatalog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {
    @Test
    public void constructor_should_set_properties() {
        Item item = new Item("Cat in The Hat", "Bo Welch", "2003-11-21") {
        };

        assertEquals("Cat in The Hat", item.getName());
        assertEquals("Bo Welch", item.getCreator());
        assertEquals("2003-11-21", item.getItemYear());
    }
}

