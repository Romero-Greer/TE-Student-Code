package com.lendingcatalog;

import java.time.LocalDate;
import java.util.UUID;

public abstract class Item {
    private String id = "";
    private String name = "";
    private String creator = "";
    //private LocalDate itemYear = null;
    private String itemYear;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCreator() {
        return creator;
    }

    /*public LocalDate getItemYear() {
        return itemYear;
    }*/

    public String getItemYear() {
        return itemYear;
    }

    public Item(String name, String creator) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.creator = creator;
    }
    public Item(String name, String creator, String itemYear) {
        this(name,creator);
        this.itemYear = itemYear;
    }
    public abstract String getItemType(); //this type will be "book","movie", or "tool" to separate
    //public abstract LocalDate getItemYear();

}
