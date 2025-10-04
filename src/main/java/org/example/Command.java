package org.example;

import java.awt.*;

public class Command {
    private Action action;
    private String data;
    private String data1;

    public Command(Action action) {
        this.action = action;
    }

    public Command(Action action, String data) {
        this.action = action;
        this.data = data;
    }

    //для реализации поиска по фамилиям от - до
    public Command(Action action, String data, String data1) {
        this.action = action;
        this.data = data;
        this.data1 = data1;
    }

    public Action getAction() {
        return action;
    }

    public String getData() {
        return data;
    }

    public Command(String data1) {
        this.data1 = data1;
    }
}
