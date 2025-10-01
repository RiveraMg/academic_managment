/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.riwi.academia;

import com.riwi.academia.db.EstudianteDAO;
import com.riwi.academia.service.EstudianteService;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author javierariza
 */
public class Academia {
        

    public static void main(String[] args) throws SQLException {
        
        System.out.println("Hello World!");
        
        EstudianteService estudianteService=new EstudianteService();
        
        estudianteService.guardarEstudiante();
        
  
        
               
        
    }
}



