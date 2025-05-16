package com.lendingcatalog;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Tool extends Item {
    private int count;
    private String type;
    private String manufacturer;
    public int getCount() {
        return count;
    }

    public String getType() {
        return type;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public Tool(String type, String manufacturer, int count){
        super(type, manufacturer);
        this.type = type;
        this.manufacturer = manufacturer;
        this.count = count;
    }

    /*@Override
    public String getItemType() {
        return "tool";
    }*/
    @Override
    public String toString() {
        return    //"Tool " + System.lineSeparator()
                  " - Type of tool: " + type + System.lineSeparator()
                + " - Manufactured by: " + manufacturer + System.lineSeparator()
                + " - Count: " + count + System.lineSeparator()
                + " - Id: " + getId() + System.lineSeparator();
        }

}
