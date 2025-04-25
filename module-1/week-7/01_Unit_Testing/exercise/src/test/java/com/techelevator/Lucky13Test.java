package com.techelevator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class Lucky13Test {
    Lucky13 lucky13 = new Lucky13();

    @Test
    public void getLucky_should_return_true_when_array_has_no_1s_or_3s() {
        assertTrue(lucky13.getLucky(new int[]{0, 2, 4}));
        assertFalse(lucky13.getLucky(new int[]{1, 2, 4}));
        assertFalse(lucky13.getLucky(new int[]{1, 3}));
        assertTrue(lucky13.getLucky(new int[]{}));
        assertTrue(lucky13.getLucky(null));
    }
}
