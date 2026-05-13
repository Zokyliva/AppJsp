/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;


import src.model.FraisEnvoi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
public class FraisEnvoiDAO {
    // CREATE
    public boolean insert(FraisEnvoi frais) throws SQLException {
        String sql = "INSERT INTO frais_envoi (idEnv, montant1, montant2, frais_env) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, frais.getIdEnv());
            pstmt.setInt(2, frais.getMontant1());
            pstmt.setInt(3, frais.getMontant2());
            pstmt.setInt(4, frais.getFraisEnv());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // READ - All
    public List<FraisEnvoi> findAll() throws SQLException {
        List<FraisEnvoi> list = new ArrayList<>();
        String sql = "SELECT * FROM frais_envoi ORDER BY montant1";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
        }
        return list;
    }
    
    // READ - By ID
    public FraisEnvoi findById(String idEnv) throws SQLException {
        String sql = "SELECT * FROM frais_envoi WHERE idEnv = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idEnv);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
        }
        return null;
    }
    
    // READ - Get frais by montant
    public int getFraisByMontant(int montant) throws SQLException {
        String sql = "SELECT frais_env FROM frais_envoi WHERE montant1 <= ? AND montant2 >= ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, montant);
            pstmt.setInt(2, montant);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("frais_env");
            }
        }
        return 0;
    }
    
    // Overload with connection for transaction
    public int getFraisByMontant(Connection conn, int montant) throws SQLException {
        String sql = "SELECT frais_env FROM frais_envoi WHERE montant1 <= ? AND montant2 >= ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, montant);
            pstmt.setInt(2, montant);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("frais_env");
            }
        }
        return 0;
    }
    
    // UPDATE
    public boolean update(FraisEnvoi frais) throws SQLException {
        String sql = "UPDATE frais_envoi SET montant1 = ?, montant2 = ?, frais_env = ? WHERE idEnv = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, frais.getMontant1());
            pstmt.setInt(2, frais.getMontant2());
            pstmt.setInt(3, frais.getFraisEnv());
            pstmt.setString(4, frais.getIdEnv());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // DELETE
    public boolean delete(String idEnv) throws SQLException {
        String sql = "DELETE FROM frais_envoi WHERE idEnv = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idEnv);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private FraisEnvoi extractFromResultSet(ResultSet rs) throws SQLException {
        return new FraisEnvoi(
            rs.getString("idEnv"),
            rs.getInt("montant1"),
            rs.getInt("montant2"),
            rs.getInt("frais_env")
        );
    }
}
