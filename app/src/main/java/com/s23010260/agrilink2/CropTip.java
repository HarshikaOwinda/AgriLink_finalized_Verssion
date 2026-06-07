package com.s23010260.agrilink2;

public class CropTip {

    private int id;
    private String title;
    private String description;

    public CropTip(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}