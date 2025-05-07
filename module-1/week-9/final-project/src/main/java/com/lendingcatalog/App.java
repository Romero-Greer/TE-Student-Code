package com.lendingcatalog;

import java.math.BigDecimal;

public class App {
    private static final String FIELD_DELIMITER = "\\|";
    private static final String FILE_BASE_PATH = "src/main/resources/";

    public static void main(String[] args) {
        App app = new App();
        app.loadData();
        app.run();

    }

    private void loadData() {

       // String[] dataset = Dataset.load();
       /* for (String data : dataset) {
            String individualData = data;
            String[] separate = individualData.split(FIELD_DELIMITER);
        }*/
    }
    private void run() {

    }

    }
