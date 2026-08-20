/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartfut_proyecto_final;
public class Horario {

    private String fecha;
    private String horaInicio;
    private String horaFin;

    public Horario(String fecha, String horaInicio, String horaFin) {
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    // compara con otro horario para ver si chocan (misma fecha y misma hora )
    public boolean verificarDisponibilidad(Horario otro) {
        if (this.fecha.equals(otro.getFecha()) && this.horaInicio.equals(otro.getHoraInicio())) {
            return false; // ya esta ocupado
        } else {
            return true; // esta libre
        }
    }

    public String mostrarHorario() {
        return "Fecha: " + fecha + " | Hora inicio: " + horaInicio + " | Hora fin: " + horaFin;
    }

    public String toString() {
        return mostrarHorario();
    }
}