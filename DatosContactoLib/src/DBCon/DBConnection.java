/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBCon;

/**
 *
 * @author garci
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/labpoo_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "123456"; 
    public Connection conectar() {
        Connection conexion = null;
        try {
            Class.forName(DRIVER);
            System.out.println("Driver JDBC cargado exitosamente.");

            conexion = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            System.out.println("Conexidbón a la base de datos exitosa.");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
            e.printStackTrace();
        }
        return conexion;
    }
}