package com.lendingcatalog;

public class Movie extends Item {
    private int releaseDate;
    public int getReleaseDate() {
        return releaseDate;
    }
    public Movie(String name, String creator, int releaseDate) {
        super(name, creator);
        this.releaseDate = releaseDate;
    }
    @Override
    public String getItemType() {
        return "movie";
    }
}
