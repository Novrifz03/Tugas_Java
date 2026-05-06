/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author novri faudzan
 */
import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Koneksi_db {
    public static Connection conn;

    
    public static void openConnection(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            System.out.println("Koneksi ke database novri_tugas BERHASIL!");

            String url = "jdbc:mysql://localhost:3306/novri_tugas";
            String user = "root";      
            String password = "";     

            conn = DriverManager.getConnection(url, user, password);

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver tidak ditemukan!");
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static Connection getConnection(){
        return conn;
    }
}
