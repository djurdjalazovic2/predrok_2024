/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class Konekcija {
    private static Konekcija instance;
    private Connection connection;

    private Konekcija() {
        String url = "jdbc:mysql://localhost:3306/predrok_2024";
        try {
            connection = DriverManager.getConnection(url,"root","");
            connection.setAutoCommit(false);
        } catch (SQLException ex) {
            Logger.getLogger(Konekcija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public static Konekcija getInstance(){
        if(instance==null)
            instance = new Konekcija();
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
    
    
    
    
}
