package com.mycompany.smartfut_proyecto_final;
import javax.swing.JOptionPane;

public class Notificacion {

    private String mensaje;
    private String fecha;
    private String tipo; // Reserva, Pago o Cancelacion

    public Notificacion(String mensaje, String fecha, String tipo) {
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.tipo = tipo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getTipo() {
        return tipo;
    }

    // muestra la notificacion en una ventanita
    public void enviarNotificacion() {
        JOptionPane.showMessageDialog(null, "[" + tipo + "] " + mensaje + "\nFecha: " + fecha,
                "Notificacion Smartfut", JOptionPane.INFORMATION_MESSAGE);
    }

    public String toString() {
        return "[" + tipo + "] " + mensaje + " (" + fecha + ")";
    }
}