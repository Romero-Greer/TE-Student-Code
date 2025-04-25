package com.techelevator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class Less20Test {
    Less20 less20 = new Less20();

    @Test
    public void isLessThanMultipleOf20_should_return_true_for_38() {
        assertTrue(less20.isLessThanMultipleOf20(38));
        assertTrue(less20.isLessThanMultipleOf20(39));
        assertFalse(less20.isLessThanMultipleOf20(40));
        assertFalse(less20.isLessThanMultipleOf20(20));
        assertFalse(less20.isLessThanMultipleOf20(0));
        assertFalse(less20.isLessThanMultipleOf20(37));
    }
}
