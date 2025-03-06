package com.example.demetra.entity;

public class UserProfile {
    private int id; // ID univoco del profilo
    private String name; // Nome del profilo
    private String description; // Descrizione del profilo

    // Costruttore vuoto
    public UserProfile() {
    }

    // Costruttore completo
    public UserProfile(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // Getter e Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Metodo toString
    @Override
    public String toString() {
        return "UserProfile{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
