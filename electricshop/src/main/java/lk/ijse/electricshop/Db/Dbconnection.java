/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;




public class Dbconnection{

    private final String DB_URL = "jdbc:mysql://localhost:3306/electricshop";
    private final String DB_USERNAME = "root";
    private final String DB_PASSWORD = "mysql";
    
    private static Dbconnection dbc;
    private Connection conn;
    
    private Dbconnection() throws SQLException {
        conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
    }
    
    public static Dbconnection getInstance() throws SQLException {
        return (dbc==null) ? dbc = new Dbconnection() : dbc;
    }
    
    public Connection getConnection() {
        return conn;
    }
    
}
    