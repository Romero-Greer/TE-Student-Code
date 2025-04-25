package com.techelevator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class FrontTimesTest {
    private final FrontTimes frontTimes = new FrontTimes();

    @Test
    public void generateString_should_return_3_copies_of_front_when_string_longer_than_3() {
        assertEquals("ChoChoCho", frontTimes.generateString("Chocolate", 3));
        assertEquals("AbcAbc", frontTimes.generateString("Abc", 2));
        assertEquals("HiHiHi", frontTimes.generateString("Hi", 3));
        assertEquals("", frontTimes.generateString("Hello", 0));
        assertEquals("", frontTimes.generateString(null, 3));
        assertEquals("", frontTimes.generateString("", 5));
    }
}
