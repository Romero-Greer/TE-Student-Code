package com.lendingcatalog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MovieTest {
    @Test
    public void constructor_should_set_properties() {
        Movie movie = new Movie("The Equalizer", "Antoine Fuqua", "2014-09-07");

        assertEquals("The Equalizer", movie.getTitle());
        assertEquals("Antoine Fuqua", movie.getDirector());
        assertEquals("2014-09-07", movie.getReleaseDate());
    }
}
