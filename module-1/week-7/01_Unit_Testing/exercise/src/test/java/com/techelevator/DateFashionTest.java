package com.techelevator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class DateFashionTest {
        DateFashion fashion = new DateFashion();

        @Test
        public void getATable_should_return_0_when_you_are_2_and_date_is_10() {
            assertEquals(0, fashion.getATable(2, 10));
            assertEquals(0, fashion.getATable(10, 2));
            assertEquals(2, fashion.getATable(9, 5));
            assertEquals(2, fashion.getATable(5, 9));
            assertEquals(1, fashion.getATable(5, 5));
            assertEquals(0, fashion.getATable(2, 2));
        }
}
