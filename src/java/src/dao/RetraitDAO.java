package src.dao;

import src.model.Retrait;
import src.model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class RetraitDAO {
    private ClientDAO clientDAO = new ClientDAO();
    private FraisRecepDAO fraisRecepDAO = new FraisRecepDAO();
    
    // CREATE with transaction
    public boolean insert(Retrait retrait) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            retrait.setIdRet(UUID.randomUUID().toString());
            
            // Calculer les frais de retrait
            int fraisRetrait = fraisRecepDAO.getFraisByMontant(retrait.getMontant());
            retrait.setFraisRetraitPaye(fraisRetrait);
            
            // Vérifier et mettre à jour le solde
            Client client = clientDAO.findById(conn, retrait.getNumtel());
            
            if (client == null) {
                throw new SQLException("Client non trouvé");
            }
            
            int totalDebit = retrait.getMontant() + fraisRetrait;
            
            if (client.getSolde() < totalDebit) {
                throw new SQLException("Solde insuffisant");
            }
            
            client.setSolde(client.getSolde() - totalDebit);
            clientDAO.update(conn, client);
            
            // Insertion - Gérer idEnv null ou vide
            String sql = "INSERT INTO retrait (idRet, numtel, montant, idEnv, frais_retrait_paye) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, retrait.getIdRet());
                pstmt.setString(2, retrait.getNumtel());
                pstmt.setInt(3, retrait.getMontant());
                
                // Si idEnv est null ou vide, mettre null dans la base
                String idEnv = retrait.getIdEnv();
                if (idEnv != null && idEnv.trim().isEmpty()) {
                    idEnv = null;
                }
                pstmt.setString(4, idEnv);
                pstmt.setInt(5, fraisRetrait);
                pstmt.executeUpdate();
            }
            
            conn.commit();
            System.out.println("Retrait effectué avec succès!");
            return true;
            
        } catch (SQLException e) {
            System.err.println("Erreur retrait: " + e.getMessage());
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }
    
    // READ - All
    public List<Retrait> findAll() throws SQLException {
        List<Retrait> retraits = new ArrayList<>();
        String sql = "SELECT * FROM retrait ORDER BY date_retrait DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                retraits.add(extractFromResultSet(rs));
            }
        }
        return retraits;
    }
    
    // READ - By Client
    public List<Retrait> findByClient(String numtel) throws SQLException {
        List<Retrait> retraits = new ArrayList<>();
        String sql = "SELECT * FROM retrait WHERE numtel = ? ORDER BY date_retrait DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                retraits.add(extractFromResultSet(rs));
            }
        }
        return retraits;
    }
    
    // READ - By Date
    public List<Retrait> findByDate(java.sql.Date date) throws SQLException {
        List<Retrait> retraits = new ArrayList<>();
        String sql = "SELECT * FROM retrait WHERE DATE(date_retrait) = ? ORDER BY date_retrait DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, date);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                retraits.add(extractFromResultSet(rs));
            }
        }
        return retraits;
    }
    
    // DELETE
    public boolean delete(String idRet) throws SQLException {
        String sql = "DELETE FROM retrait WHERE idRet = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idRet);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // READ - By Client and Date Range (CORRIGÉ: utilise java.sql.Date)
    public List<Retrait> findByClientAndDateRange(String numtel, java.sql.Date startDate, java.sql.Date endDate) throws SQLException {
        List<Retrait> retraits = new ArrayList<>();
        String sql = "SELECT * FROM retrait WHERE numtel = ? AND DATE(date_retrait) BETWEEN ? AND ? ORDER BY date_retrait";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            pstmt.setDate(2, startDate);
            pstmt.setDate(3, endDate);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                retraits.add(extractFromResultSet(rs));
            }
        }
        return retraits;
    }
    
    private Retrait extractFromResultSet(ResultSet rs) throws SQLException {
        Retrait retrait = new Retrait();
        retrait.setIdRet(rs.getString("idRet"));
        retrait.setNumtel(rs.getString("numtel"));
        retrait.setMontant(rs.getInt("montant"));
        retrait.setDateRetrait(rs.getTimestamp("date_retrait"));
        retrait.setIdEnv(rs.getString("idEnv"));
        retrait.setFraisRetraitPaye(rs.getInt("frais_retrait_paye"));
        return retrait;
    }
}