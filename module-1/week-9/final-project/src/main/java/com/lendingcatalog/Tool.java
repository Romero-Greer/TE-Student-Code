package com.lendingcatalog;

public class Tool extends Item {
    private int count;
    public int getCount() {
        return count;
    }
    public Tool(String name, String creator, int count){
        super(name, creator);
        this.count = count;
    }

    @Override
    public String getItemType() {
        return "tool";
    }
}
