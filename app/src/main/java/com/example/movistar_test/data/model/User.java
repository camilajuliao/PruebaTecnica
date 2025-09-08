package com.example.movistar_test.data.model;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("mail")
    private String mail;

    @SerializedName("numero_movil")
    private long numeroMovil;


    public User(int id, String name, String mail, long numeroMovil) {
        this.id = id;
        this.name = name;
        this.mail = mail;
        this.numeroMovil = numeroMovil;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }

    public long getNumeroMovil() { return numeroMovil; }
    public void setNumeroMovil(long numeroMovil) { this.numeroMovil = numeroMovil; }

    public String getNumeroMovilAsString() {
        return String.valueOf(numeroMovil);
    }
}