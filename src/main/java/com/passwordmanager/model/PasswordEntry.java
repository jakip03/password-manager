package com.passwordmanager.model;

public class PasswordEntry {
    private int id;
    private String site;
    private String username;
    private String password;

    // Constructors
    public PasswordEntry() {}

    public PasswordEntry(String site, String username, String password) {
        this.site = site;
        this.username = username;
        this.password = password;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSite() { return site; }
    public void setSite(String site) { this.site = site; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}