/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.riwi.academia.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Coder
 */
public class ConnectionDB {
    private static final String url = "jdbc:mysql://localhost:3306/academic_management";
    private static final String user = "root";
    private static final String password = "Qwe.123*";
    
    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(url,user,password);
        
    }
    
}
    
