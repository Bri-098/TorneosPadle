/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.entidades;

/**
 *
 * @author icesp
 */
public class Torneo {
    //Atributos
    private String torneo;
    private Club club;
    private String fecha;
    private double precio;
    private int nivel;
    
    //Constructores
    public Torneo(String torneo, Club club, String fecha, double precio, int nivel) {
        this.torneo = torneo;
        this.club = club;
        this.fecha = fecha;
        this.precio = precio;
        this.nivel = nivel;
    }

    public Torneo() {
    }
    
    //To string
    @Override
    public String toString() {
        return "Torneo{" + "torneo=" + torneo + ", club=" + club + ", fecha=" + fecha + ", precio=" + precio + ", nivel=" + nivel + '}';
    }
    
    //getters y setters

    public String getTorneo() {
        return torneo;
    }

    public void setTorneo(String torneo) {
        this.torneo = torneo;
    }

    public Club getClub() {
        return club;
    }

    public void setClub(Club club) {
        this.club = club;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    
}
