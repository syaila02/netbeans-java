/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.*;
import javax.swing.JOptionPane;

public class Koneksi {
    public static Connection getConnection() {
        String username = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/perpustakaan";

        try {
            Connection cn = DriverManager.getConnection(url, username, password);
            JOptionPane.showMessageDialog(null, "Berhasil Koneksi");
            return cn;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Koneksi");
            return null;
        }
    }
    
}
