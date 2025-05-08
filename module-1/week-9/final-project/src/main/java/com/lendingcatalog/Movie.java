package com.lendingcatalog;

import java.time.LocalDate;

public class Movie extends Item {
    private LocalDate releaseDate;
    private String title;
    private String director;
    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public Movie(String title, String director, LocalDate releaseDate) {
        super(title, director);
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
    }
    @Override
    public String getItemType() {
        return "movie";
    }

    @Override
    public String toString() {
        return "* " + title + System.lineSeparator()
                + " - Directed by: " + director + System.lineSeparator()
                + " - Released: " + releaseDate + System.lineSeparator()
                + " - Id: " + getId() + System.lineSeparator();
    }
}
