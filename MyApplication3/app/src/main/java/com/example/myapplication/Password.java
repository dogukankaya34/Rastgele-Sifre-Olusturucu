package com.example.myapplication;

public class Password {
    private int id;
    private String value;
    private String label;

    public Password(int id, String value, String label) {
        this.id = id;
        this.value = value;
        this.label = label;
    }

    public Password(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public int getId() { return id; }
    public String getValue() { return value; }
    public String getLabel() { return label; }
}
