package com.polarbear.todo.models;

import lombok.Getter;

public class TodoModel {

    @Getter
    private final int id;
    private String title;
    private String details;


    public TodoModel(int id, String title, String details) {
        this.id = id;
        this.title = title;
        this.details = details;
    }

    public void setData(String title, String details) {
        this.title = title;
        this.details = details;
    }

    public String getTitle() {
        return title;
    }

    public String getDetails() {
        return details;
    }
}
