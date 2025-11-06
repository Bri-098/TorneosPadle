/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.modelos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.torneospadel.entidades.Jugador;

/**
 *
 * @author icesp
 */
public class JugadorModel {
    Conexion con = new Conexion();
    
    public boolean crear(Jugador jugador){
        try {
            con.insert("INSERT INTO jugadores(nombre,correo, telefono,nivel, ciudad,edad)"
            + " values ('"+jugador.getNombre()+"','"+jugador.getCorreo()+"','"+jugador.getTelefono()+"','"+jugador.getNivel()+"','"+jugador.getCiudad()+"',"+jugador.getEdad()+")");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public void editar(){}
    
    public void eliminar(){}
    
    public ArrayList<Jugador> listar(){
        //lista vacia de jugadores
        ArrayList<Jugador> lista = new ArrayList<Jugador>();
        //resultset con los registros de jugadores que encontro en la database
        ResultSet rs = con.select("SELECT * FROM jugadores");
        try {
            while (rs.next()) {
                //por cada registro, se añade un nuevo jugador a la lista vaciaa
                lista.add(new Jugador(
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getInt("nivel"),
                        rs.getString("ciudad"),
                        rs.getInt("edad")
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(JugadorModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return lista;
    }
    
    public void ver(){}
    
    public void iniciarSesion(){}
}
