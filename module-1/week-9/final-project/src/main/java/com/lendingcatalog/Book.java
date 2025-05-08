package com.lendingcatalog;

import java.time.LocalDate;

public class Book extends Item {
    private LocalDate publishDate;
    private String title;
    private String author;

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Book (String title, String author, LocalDate publishDate){
        super(title, author);
        this.title = title;
        this.author = author;
        this.publishDate = publishDate;
    }

    @Override
    public String getItemType() {
        return "book";
    }
    @Override
    public String toString() {
        return "* " + title + System.lineSeparator()
                + " - Written by: " + author + System.lineSeparator()
                + " - Published: " + publishDate + System.lineSeparator()
                + " - Id: " + getId() + System.lineSeparator();
    }
}
