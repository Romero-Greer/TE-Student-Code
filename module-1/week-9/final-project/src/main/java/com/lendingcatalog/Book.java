package com.lendingcatalog;

public class Book extends Item {
    private int publishDate;

    public int getPublishDate() {
        return publishDate;
    }
    public Book (String name, String creator, int publishDate){
        super(name, creator);
        this.publishDate = publishDate;
    }

    @Override
    public String getItemType() {
        return "book";
    }
}
