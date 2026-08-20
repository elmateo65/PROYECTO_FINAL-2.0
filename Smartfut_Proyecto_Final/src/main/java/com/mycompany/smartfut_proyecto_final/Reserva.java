/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartfut_proyecto_final;
public class Reserva {

    private int idReserva;
    private String estado; // Pendiente, Confirmada o Cancelada
    private Usuario usuario;
    private Cancha cancha;
    private Horario horario;

    public Reserva(int idReserva, Usuario usuario, Cancha cancha, Horario horario) {
        this.idReserva = idReserva;
        this.usuario = usuario;
        this.cancha = cancha;
        this.horario = horario;
        this.estado = "Pendiente";
    }

    public int getIdReserva() {
        return idReserva;
    }

    public String getEstado() {
        return estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public Horario getHorario() {
        return horario;
    }

    // deja la reserva en pendiente
    public String crearReserva() {
        this.estado = "Pendiente";
        return "Reserva creada. Falta pagar para confirmarla.";
    }

    public String cancelarReserva() {
        this.estado = "Cancelada";
        return "Reserva cancelada.";
    }

    public String confirmarReserva() {
        this.estado = "Confirmada";
        return "Reserva confirmada.";
    }

    public String toString() {
        return "Reserva #" + idReserva + " | Usuario: " + usuario.getNombre()
                + " | Cancha: " + cancha.getNombre() + " | " + horario.mostrarHorario()
                + " | Estado: " + estado;
    }
}