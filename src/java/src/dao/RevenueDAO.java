/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;


import java.sql.*;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author Zoky_liva
 */
public class RevenueDAO {
    // Recette totale (somme des frais d'envoi + frais de retrait)
    public Map<String, Object> getTotalRevenue() throws SQLException {
        Map<String, Object> revenue = new HashMap<>();
        String sql = "SELECT " +
                     "COALESCE(SUM(frais_env_applied), 0) as total_frais_envoi, " +
                     "COALESCE(SUM(frais_retrait_applied), 0) as total_frais_retrait " +
                     "FROM envoi";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                int fraisEnvoi = rs.getInt("total_frais_envoi");
                int fraisRetrait = rs.getInt("total_frais_retrait");
                revenue.put("fraisEnvoi", fraisEnvoi);
                revenue.put("fraisRetrait", fraisRetrait);
                revenue.put("total", fraisEnvoi + fraisRetrait);
                
                // Compter le nombre de transactions
                revenue.put("nbEnvois", getNombreEnvois());
                revenue.put("nbRetraits", getNombreRetraits());
            }
        }
        return revenue;
    }
    
    // Recette par période
    public Map<String, Object> getRevenueByPeriod(String startDate, String endDate) throws SQLException {
        Map<String, Object> revenue = new HashMap<>();
        String sql = "SELECT " +
                     "COALESCE(SUM(frais_env_applied), 0) as total_frais_envoi, " +
                     "COALESCE(SUM(frais_retrait_applied), 0) as total_frais_retrait " +
                     "FROM envoi " +
                     "WHERE DATE(date_envoi) BETWEEN ? AND ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, startDate);
            pstmt.setString(2, endDate);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int fraisEnvoi = rs.getInt("total_frais_envoi");
                int fraisRetrait = rs.getInt("total_frais_retrait");
                revenue.put("fraisEnvoi", fraisEnvoi);
                revenue.put("fraisRetrait", fraisRetrait);
                revenue.put("total", fraisEnvoi + fraisRetrait);
                
                // Compter le nombre de transactions sur la période
                revenue.put("nbEnvois", getNombreEnvois(startDate, endDate));
                revenue.put("nbRetraits", getNombreRetraits(startDate, endDate));
            }
        }
        return revenue;
    }
    
    private int getNombreEnvois() throws SQLException {
        String sql = "SELECT COUNT(*) as nb FROM envoi";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("nb");
        }
        return 0;
    }
    
    private int getNombreRetraits() throws SQLException {
        String sql = "SELECT COUNT(*) as nb FROM retrait";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("nb");
        }
        return 0;
    }
    
    private int getNombreEnvois(String startDate, String endDate) throws SQLException {
        String sql = "SELECT COUNT(*) as nb FROM envoi WHERE DATE(date_envoi) BETWEEN ? AND ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, startDate);
            pstmt.setString(2, endDate);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt("nb");
        }
        return 0;
    }
    
    private int getNombreRetraits(String startDate, String endDate) throws SQLException {
        String sql = "SELECT COUNT(*) as nb FROM retrait WHERE DATE(date_retrait) BETWEEN ? AND ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, startDate);
            pstmt.setString(2, endDate);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt("nb");
        }
        return 0;
    }
}
