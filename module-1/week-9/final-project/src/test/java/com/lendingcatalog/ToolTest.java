package com.lendingcatalog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ToolTest {
    @Test
    public void constructor_should_set_properties() {
        Tool tool = new Tool("hammer", "Milwaukee", 17);

        assertEquals("hammer", tool.getType());
        assertEquals("Milwaukee", tool.getManufacturer());
        assertEquals(17, tool.getCount());
    }
}
