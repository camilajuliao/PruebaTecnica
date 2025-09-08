package com.example.movistar_test.data.model;

import com.google.gson.annotations.SerializedName;

public class Cupos {
    @SerializedName("id")
    private int id;
    @SerializedName("saldo")
    private double saldo;
    @SerializedName("numero_movil")
    private long numeroMovil;
    @SerializedName("plataforma")
    private int plataforma;
    @SerializedName("plataforma_nombre")
    private String plataformaNombre;

    public Cupos(int id, double saldo, long numeroMovil, int plataforma, String plataformaNombre) {
        setId(id);
        setSaldo(saldo);
        setNumeroMovil(numeroMovil);
        setPlataforma(plataforma);
        setPlataformaNombre(plataformaNombre);
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public long getNumeroMovil() { return numeroMovil; }
    public void setNumeroMovil(long numeroMovil) { this.numeroMovil = numeroMovil; }

    public int getPlataforma() { return plataforma; }
    public void setPlataforma(int plataforma) { this.plataforma = plataforma; }

    public String getPlataformaNombre() { return plataformaNombre; }
    public void setPlataformaNombre(String plataformaNombre) { this.plataformaNombre = plataformaNombre; }
}

