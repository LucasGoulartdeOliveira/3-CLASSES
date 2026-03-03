package com.SGP.modelos;

public class Celular {

    private String marca;
    private String modelo;
    private int bateria;

    public Celular() {
    }

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void carregar() {
        bateria += 10;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getBateria() {
        return bateria;
    }

    public void setBateria(int bateria) {
        this.bateria = bateria;
    }

    public String toString() {
        return "Marca: " + marca +
               ", Modelo: " + modelo +
               ", Bateria: " + bateria;
    }
}