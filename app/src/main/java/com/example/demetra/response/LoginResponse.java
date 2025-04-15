package com.example.demetra.response;

public class LoginResponse {
    private String message;
    private String name;
    private String surname;
    private String profileid;
    private String token;

    private int id;

    // Costruttore
    public LoginResponse(String message, String name, String surname, String profileid, String token) {
        this.message = message;
        this.name = name;
        this.surname = surname;
        this.profileid = profileid;
        this.token = token;
    }

    // Getter e Setter
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public String getProfileid() {
        return profileid;
    }

    public void setProfileid(String profileid) {
        this.profileid = profileid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    // Metodo toString per visualizzare facilmente la risposta
    @Override
    public String toString() {
        return "LoginResponse{" +
                "message='" + message + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", profileid='" + profileid + '\'' +
                ", token='" + token + '\'' +
                '}';
    }
}
