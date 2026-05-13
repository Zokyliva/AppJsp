/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.dao;

import src.model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
public class ClientDAO {
    // CREATE
    public boolean insert(Client client) throws SQLException {
        String sql = "INSERT INTO client (numtel, nom, sexe, age, solde, mail) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, client.getNumtel());
            pstmt.setString(2, client.getNom());
            pstmt.setString(3, client.getSexe());
            pstmt.setInt(4, client.getAge());
            pstmt.setInt(5, client.getSolde());
            pstmt.setString(6, client.getMail());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // READ - All
    public List<Client> findAll() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client ORDER BY nom";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Client c = new Client();
                c.setNumtel(rs.getString("numtel"));
                c.setNom(rs.getString("nom"));
                c.setSexe(rs.getString("sexe"));
                c.setAge(rs.getInt("age"));
                c.setSolde(rs.getInt("solde"));
                c.setMail(rs.getString("mail"));
                clients.add(c);
            }
        }
        return clients;
    }
    
    // READ - By ID (avec connexion normale)
    public Client findById(String numtel) throws SQLException {
        String sql = "SELECT * FROM client WHERE numtel = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Client c = new Client();
                c.setNumtel(rs.getString("numtel"));
                c.setNom(rs.getString("nom"));
                c.setSexe(rs.getString("sexe"));
                c.setAge(rs.getInt("age"));
                c.setSolde(rs.getInt("solde"));
                c.setMail(rs.getString("mail"));
                return c;
            }
        }
        return null;
    }
    
    // READ - By ID (avec connexion existante pour transaction)
    public Client findById(Connection conn, String numtel) throws SQLException {
        String sql = "SELECT * FROM client WHERE numtel = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Client c = new Client();
                c.setNumtel(rs.getString("numtel"));
                c.setNom(rs.getString("nom"));
                c.setSexe(rs.getString("sexe"));
                c.setAge(rs.getInt("age"));
                c.setSolde(rs.getInt("solde"));
                c.setMail(rs.getString("mail"));
                return c;
            }
        }
        return null;
    }
    
    // UPDATE (avec connexion normale)
    public boolean update(Client client) throws SQLException {
        String sql = "UPDATE client SET nom = ?, sexe = ?, age = ?, solde = ?, mail = ? WHERE numtel = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, client.getNom());
            pstmt.setString(2, client.getSexe());
            pstmt.setInt(3, client.getAge());
            pstmt.setInt(4, client.getSolde());
            pstmt.setString(5, client.getMail());
            pstmt.setString(6, client.getNumtel());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // UPDATE (avec connexion existante pour transaction)
    public boolean update(Connection conn, Client client) throws SQLException {
        String sql = "UPDATE client SET nom = ?, sexe = ?, age = ?, solde = ?, mail = ? WHERE numtel = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, client.getNom());
            pstmt.setString(2, client.getSexe());
            pstmt.setInt(3, client.getAge());
            pstmt.setInt(4, client.getSolde());
            pstmt.setString(5, client.getMail());
            pstmt.setString(6, client.getNumtel());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // DELETE
    public boolean delete(String numtel) throws SQLException {
        String sql = "DELETE FROM client WHERE numtel = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // SEARCH with LIKE
    public List<Client> search(String keyword) throws SQLException {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client WHERE nom LIKE ? OR numtel LIKE ? OR mail LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Client c = new Client();
                c.setNumtel(rs.getString("numtel"));
                c.setNom(rs.getString("nom"));
                c.setSexe(rs.getString("sexe"));
                c.setAge(rs.getInt("age"));
                c.setSolde(rs.getInt("solde"));
                c.setMail(rs.getString("mail"));
                clients.add(c);
            }
        }
        return clients;
    }
}
