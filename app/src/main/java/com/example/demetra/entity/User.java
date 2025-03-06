package com.example.demetra.entity;

import java.time.LocalDate;

public class User {

    private int id;
    private String name;
    private String surname;
    private String email;
    private int profileId; // Riferimento a user_profiles
    private String passwordHash;
    private boolean flagCommitRegistration;
    private LocalDate registrationDate;
    private LocalDate lastModifiedDate;
    private LocalDate createdAt;
    private String location; // Coordinate geografiche (es. "lat,lon")
    private String address;

    // Costruttore vuoto
    public User() {
    }

    // Costruttore completo
    public User(int id, String name, String surname, String email, int profileId, String passwordHash,
                boolean flagCommitRegistration, LocalDate registrationDate, LocalDate lastModifiedDate,
                LocalDate createdAt, String location, String address) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.profileId = profileId;
        this.passwordHash = passwordHash;
        this.flagCommitRegistration = flagCommitRegistration;
        this.registrationDate = registrationDate;
        this.lastModifiedDate = lastModifiedDate;
        this.createdAt = createdAt;
        this.location = location;
        this.address = address;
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

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getProfileId() {
        return profileId;
    }

    public void setProfileId(int profileId) {
        this.profileId = profileId;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public boolean isFlagCommitRegistration() {
        return flagCommitRegistration;
    }

    public void setFlagCommitRegistration(boolean flagCommitRegistration) {
        this.flagCommitRegistration = flagCommitRegistration;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public LocalDate getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(LocalDate lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Metodo toString
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", profileId=" + profileId +
                ", passwordHash='" + passwordHash + '\'' +
                ", flagCommitRegistration=" + flagCommitRegistration +
                ", registrationDate=" + registrationDate +
                ", lastModifiedDate=" + lastModifiedDate +
                ", createdAt=" + createdAt +
                ", location='" + location + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}