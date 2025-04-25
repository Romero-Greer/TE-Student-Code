package com.techelevator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Arrays;
public class FinderTest {
    private final Finder finder = new Finder();

    @Test
    public void findLargest_should_return_largest_value_in_list() {
        List<Integer> input = Arrays.asList(3, 9, 2, 5);
        assertEquals(9, finder.findLargest(input));
        input = Arrays.asList(5, 5, 5, 5);
        assertEquals(5, finder.findLargest(input));
        input = Arrays.asList(-5, -2, -10, -1);
        assertEquals(-1, finder.findLargest(input));
        assertNull(finder.findLargest(input));
        input = Arrays.asList(3, null, 5);
    }
}
