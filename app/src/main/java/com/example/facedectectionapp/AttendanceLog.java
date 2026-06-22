package com.example.facedectectionapp;

public class AttendanceLog {
    private int id;
    private String name;
    private String regNumber;
    private boolean present;

    public AttendanceLog(int id, String name, String regNumber, boolean present) {
        this.id = id;
        this.name = name;
        this.regNumber = regNumber;
        this.present = present;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public boolean isPresent() {
        return present;
    }
}
