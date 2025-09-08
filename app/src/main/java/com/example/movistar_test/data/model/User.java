package com.example.movistar_test.data.model;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("ID")
    private int id;

    @SerializedName("NAME")
    private String name;

    @SerializedName("MAIL")
    private String mail;

    @SerializedName("NUMERO_MOVIL")
    private String numero_movil;

    public User(int id, String name, String mail, String numeroMovil) {
        setId(id);
        setName(name);
        setMail(mail);
        setNumero_movil(numeroMovil);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }

    public String getNumero_movil() { return numero_movil; }
    public void setNumero_movil(String numero_movil) { this.numero_movil = numero_movil; }
}
