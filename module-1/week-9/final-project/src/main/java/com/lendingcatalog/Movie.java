package com.lendingcatalog;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Movie extends Item {
    private String releaseDate;
    private String title;
    private String director;

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public Movie(String title, String director, String releaseDate) {
        super(title, director, releaseDate);
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
    }
    /*@Override
    public String getItemType() {
        return "movie";
    }*/

    @Override
    public String toString() {
        return    //"Movie " + System.lineSeparator()
                  " - Movie title: " + title + System.lineSeparator()
                + " - Directed by: " + director + System.lineSeparator()
                + " - Released: " + releaseDate + System.lineSeparator()
                + " - Id: " + getId() + System.lineSeparator();
    }
}
