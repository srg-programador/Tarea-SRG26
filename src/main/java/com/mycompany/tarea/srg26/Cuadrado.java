/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tarea.srg26;

/**
 *
 * @author Usuario
 */
public class Cuadrado implements Figura {
    private int lado;

    public Cuadrado(int lado) {
        this.lado = (lado < 0) ? 0 : lado;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = (lado < 0) ? 0 : lado;
    }

    @Override
    public String toString() {
        return "Cuadrado{" + "lado=" + lado + '}';
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}
