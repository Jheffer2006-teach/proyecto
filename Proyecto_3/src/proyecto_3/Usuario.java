/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_3;

/**
 *
 * @author jose
 */
public class Usuario {
    private String Nombre;
    private int ID;
    private int Contraseña;
    
    public Usuario(String Nombre, int ID, int Contraseña) {
        this.Nombre = Nombre;
        this.ID = ID;
        this.Contraseña = Contraseña;
    }

    /**
     * @return the Nombre
     */
    public String getNombre() {
        return Nombre;
    }

    /**
     * @return the ID
     */
    public int getID() {
        return ID;
    }

    /**
     * @return the Contraseña
     */
    public int getContraseña() {
        return Contraseña;
    } 
}

