/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;


import src.model.FraisRecep;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
public class FraisRecepDAO {
    // CREATE
    public boolean insert(FraisRecep frais) throws SQLException {
        String sql = "INSERT INTO frais_recep (idRec, montant1, montant2, frais_rec) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, frais.getIdRec());
            pstmt.setInt(2, frais.getMontant1());
            pstmt.setInt(3, frais.getMontant2());
            pstmt.setInt(4, frais.getFraisRec());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // READ - All
    public List<FraisRecep> findAll() throws SQLException {
        List<FraisRecep> list = new ArrayList<>();
        String sql = "SELECT * FROM frais_recep ORDER BY montant1";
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
    public FraisRecep findById(String idRec) throws SQLException {
        String sql = "SELECT * FROM frais_recep WHERE idRec = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idRec);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
        }
        return null;
    }
    
    // READ - Get frais by montant
    public int getFraisByMontant(int montant) throws SQLException {
        String sql = "SELECT frais_rec FROM frais_recep WHERE montant1 <= ? AND montant2 >= ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, montant);
            pstmt.setInt(2, montant);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("frais_rec");
            }
        }
        return 0;
    }
    
    // Overload with connection for transaction
    public int getFraisByMontant(Connection conn, int montant) throws SQLException {
        String sql = "SELECT frais_rec FROM frais_recep WHERE montant1 <= ? AND montant2 >= ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, montant);
            pstmt.setInt(2, montant);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("frais_rec");
            }
        }
        return 0;
    }
    
    // UPDATE
    public boolean update(FraisRecep frais) throws SQLException {
        String sql = "UPDATE frais_recep SET montant1 = ?, montant2 = ?, frais_rec = ? WHERE idRec = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, frais.getMontant1());
            pstmt.setInt(2, frais.getMontant2());
            pstmt.setInt(3, frais.getFraisRec());
            pstmt.setString(4, frais.getIdRec());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // DELETE
    public boolean delete(String idRec) throws SQLException {
        String sql = "DELETE FROM frais_recep WHERE idRec = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idRec);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private FraisRecep extractFromResultSet(ResultSet rs) throws SQLException {
        return new FraisRecep(
            rs.getString("idRec"),
            rs.getInt("montant1"),
            rs.getInt("montant2"),
            rs.getInt("frais_rec")
        );
    }
}
