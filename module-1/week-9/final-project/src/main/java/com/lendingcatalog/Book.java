package com.lendingcatalog;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Book extends Item {
    private String publishDate;
    private String title;
    private String author;

    public String getPublishDate() {
        return publishDate;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Book (String title, String author, String publishDate){
        super(title, author, publishDate);
        this.title = title;
        this.author = author;
        this.publishDate = publishDate;
    }

   /* @Override
    public String getItemType() {
        return "book";
    }*/

    @Override
    public String toString() {
        return    //"Book " + System.lineSeparator()
                  " - Book title: " + title + System.lineSeparator()
                + " - Written by: " + author + System.lineSeparator()
                + " - Published: " + publishDate + System.lineSeparator()
                + " - Id: " + getId() + System.lineSeparator();
    }
}
