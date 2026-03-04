/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa.conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jacki
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/empresa_empleados";
    private static final String USER = "ERIKSERVER";
    private static final String PASSWORD = "131223"; 

    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa a la base de datos.");
            return conn;
        } catch (SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
            return null;
        }
    }
}

