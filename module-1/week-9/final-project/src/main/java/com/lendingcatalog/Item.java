package com.lendingcatalog;

import java.util.UUID;

public abstract class Item {
    private String id = "";
    private String name = "";
    private String creator = "";

    public String getId() {
        return id;
    }


    public Item(String name, String creator) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.creator = creator;
    }
    public abstract String getItemType(); //this type will be "book","movie", or "tool" to separate

}
