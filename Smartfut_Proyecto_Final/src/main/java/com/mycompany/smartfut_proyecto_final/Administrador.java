package com.mycompany.smartfut_proyecto_final;
import javax.swing.JOptionPane;

public class Administrador {
    
    private int idAdministrador;
    private String nombre;
    private String usuario;
    private String contrasenha;
    

    public Administrador(int idAdministrador, String nombre, String usuario, String contrasenha) {
        this.idAdministrador = idAdministrador;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasenha = contrasenha;
    }

    public int getIdAdministrador() {
        return idAdministrador;
    }

    public void setIdAdministrador(int idAdministrador) {
        this.idAdministrador = idAdministrador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenha() {
        return contrasenha;
    }

    public void setContrasenha(String contrasenha) {
        this.contrasenha = contrasenha;
    }
    
    public boolean validarCredenciales(String u, String c){
        
        if (this.usuario.equals(u) && this.contrasenha.equals(c)) {
            return true;
            }
        return false;
    }
    
public String agregarCancha(Smartfut_Proyecto_Final sistema, Cancha nuevaCancha) {
    
    Cancha[] lista = sistema.getListaCanchas();
    int cantidad = sistema.getCantidadCanchas();

        if (cantidad < lista.length) {
            lista[cantidad] = nuevaCancha;
            sistema.setCantidadCanchas(cantidad + 1);
            return "Cancha agregada correctamente: " + nuevaCancha.getNombre();
        } else {
            return "No hay espacio para mas canchas.";
        }
}
     
public String eliminarCancha(Smartfut_Proyecto_Final sistema, int idCancha) {
    
    Cancha[] lista = sistema.getListaCanchas();
    int cantidad = sistema.getCantidadCanchas();
    int i = 0;
    int posicion = -1;

        while (i < cantidad) {
            if (lista[i].getIdCancha() == idCancha) {
                posicion = i;
            }
            i = i + 1;
        }
        
        if (posicion == -1) {
            return "No se encontro una cancha con ese ID.";
        } else {
            int j = posicion;
            while (j < cantidad - 1) {
                lista[j] = lista[j + 1];
                j = j + 1;
            }
            
            sistema.setCantidadCanchas(cantidad - 1);
            return "Cancha eliminada correctamente.";
        }
       }

public String gestionarReservas(Smartfut_Proyecto_Final sistema) {
    
    Reserva[] lista = sistema.getListaReservas();
    int cantidad = sistema.getCantidadReservas();
    String texto = "=== TODAS LAS RESERVAS ===\n";
    int i = 0;

    while (i < cantidad) {
        texto = texto + lista[i].toString() + "\n";
        i = i + 1;
        }
    
    if (cantidad == 0) {
            texto = "No hay reservas registradas en el sistema.";
    }
    return texto;
    }
}

