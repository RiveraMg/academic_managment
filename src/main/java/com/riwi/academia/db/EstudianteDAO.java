/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.riwi.academia.db;

import com.riwi.academia.domain.Estudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Coder
 */
public class EstudianteDAO {
    public static void guardarEstudiante(Estudiante estudiante) throws SQLException{
        
        String sql = "INSERT INTO estudiantes(nombre, edad) VALUES (?,?)";
        
        try (Connection conn = ConnectionDB.getConexion(); 
                PreparedStatement ps = conn.prepareStatement(sql,java.sql.Statement.RETURN_GENERATED_KEYS)){
                ps.setString(1, estudiante.getNombre());
                ps.setInt(2, estudiante.getEdad());
                
                
                ps.executeUpdate();
            
        }
                
    }    
               
}
