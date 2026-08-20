/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartfut_proyecto_final;

import javax.swing.JOptionPane;

/**
 *
 * @author Mathe
 */
public class Cancha {
    private int idCancha;
    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    
    public Cancha(int idCancha, String nombre, String tipo, double precioHora, boolean disponible) {
        this.idCancha = idCancha;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = disponible;
    }

    public int getIdCancha() {
        return idCancha;
    }

    public void setIdCancha(int idCancha) {
        this.idCancha = idCancha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

   
    
public String mostrarInformacion() {
        String estado = "";
        if (disponible) {
            estado = "Disponible";
        } else {
            estado = "No disponible";
        }
        
        return "Cancha " + idCancha + " - " + nombre + " (" + tipo + ") | Precio: c" + precioHora + " | Estado: " + estado;
    }

    public void cambiarEstado() {
        disponible = !disponible;
        JOptionPane.showMessageDialog(null, "El estado de la cancha " + nombre + " cambio.");
    }    
}

