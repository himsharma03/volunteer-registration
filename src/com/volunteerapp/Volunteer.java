package com.volunteerapp;

public class Volunteer {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String role;
    private String availability;
    private String resumePath;

    public Volunteer(String name, String email, String phone, String role, String availability, String resumePath) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.availability = availability;
        this.resumePath = resumePath;
    }

    public Volunteer(int id, String name, String email, String phone, String role, String availability, String resumePath) {
        this(name, email, phone, role, availability, resumePath);
        this.id = id;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }
    public String getAvailability() { return availability; }
    public String getResumePath() { return resumePath; }
}
