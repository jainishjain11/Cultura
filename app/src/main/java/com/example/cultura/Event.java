package com.example.cultura;

import android.graphics.Bitmap;

public class Event {
    public int id;
    public String name, date, time, category, type, location, description, organizer, contact;
    public int maxAttendees;
    public Bitmap image;

    public Event(int id, String name, String date, String time, String category, String type, String location, String description,
                 int maxAttendees, String organizer, String contact, Bitmap image) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.time = time;
        this.category = category;
        this.type = type;
        this.location = location;
        this.description = description;
        this.maxAttendees = maxAttendees;
        this.organizer = organizer;
        this.contact = contact;
        this.image = image;
    }
}
