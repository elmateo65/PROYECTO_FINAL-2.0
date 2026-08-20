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
public class Usuario {
    private int idUsuario;
    private String nombre;
    private String telefono;
    private String correo;
    private String contrasena;

    public Usuario(int idUsuario, String nombre, String telefono, String correo, String contrasena) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    
 
    public String registrarse() {
        
        return "Usuario registrado con exito: " + nombre;
    }

    public boolean iniciarSesion(String correoIngresado, String contrasenaIngresada) {
        
        if (this.correo.equals(correoIngresado) && this.contrasena.equals(contrasenaIngresada)) {
            return true;
            
        } else {
            return false;
        }
    }

    public void actualizarDatos(String nuevoTelefono, String nuevoCorreo) {
        telefono = nuevoTelefono;
        correo = nuevoCorreo;
        JOptionPane.showMessageDialog(null, "Datos actualizados correctamente.");
      } 
}

