package com.example.cultura;

public class EventModel {
    private String title;
    private String description;
    private String date;
    private byte[] image;

    public EventModel(String title, String description, String date, byte[] image) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public byte[] getImage() {
        return image;
    }
}
