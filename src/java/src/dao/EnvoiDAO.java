package src.dao;

import src.model.Envoi;
import src.model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EnvoiDAO {
    private FraisEnvoiDAO fraisEnvoiDAO = new FraisEnvoiDAO();
    private FraisRecepDAO fraisRecepDAO = new FraisRecepDAO();
    private ClientDAO clientDAO = new ClientDAO();
    
    // CREATE with transaction
    public boolean insert(Envoi envoi) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Calculer les frais
            int fraisEnv = fraisEnvoiDAO.getFraisByMontant(envoi.getMontant());
            int fraisRetrait = fraisRecepDAO.getFraisByMontant(envoi.getMontant());
            
            envoi.setFraisEnvApplied(fraisEnv);
            envoi.setFraisRetraitApplied(fraisRetrait);
            envoi.setIdEnv(UUID.randomUUID().toString());
            
            // Vérifier et mettre à jour les soldes
            Client envoyeur = clientDAO.findById(conn, envoi.getNumEnvoyeur());
            Client recepteur = clientDAO.findById(conn, envoi.getNumRecepteur());
            
            if (envoyeur == null || recepteur == null) {
                throw new SQLException("Client non trouvé");
            }
            
            int totalDebit = envoi.getMontant() + fraisEnv;
            if (envoi.isPayerFraisRetrait()) {
                totalDebit += fraisRetrait;
            }
            
            if (envoyeur.getSolde() < totalDebit) {
                throw new SQLException("Solde insuffisant");
            }
            
            // Mise à jour des soldes
            envoyeur.setSolde(envoyeur.getSolde() - totalDebit);
            recepteur.setSolde(recepteur.getSolde() + envoi.getMontant());
            
            clientDAO.update(conn, envoyeur);
            clientDAO.update(conn, recepteur);
            
            // Insertion de l'envoi
            String sql = "INSERT INTO envoi (idEnv, numEnvoyeur, numRecepteur, montant, payer_frais_retrait, raison, frais_env_applied, frais_retrait_applied) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, envoi.getIdEnv());
                pstmt.setString(2, envoi.getNumEnvoyeur());
                pstmt.setString(3, envoi.getNumRecepteur());
                pstmt.setInt(4, envoi.getMontant());
                pstmt.setBoolean(5, envoi.isPayerFraisRetrait());
                pstmt.setString(6, envoi.getRaison());
                pstmt.setInt(7, fraisEnv);
                pstmt.setInt(8, fraisRetrait);
                pstmt.executeUpdate();
            }
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }
    
    // READ - All
    public List<Envoi> findAll() throws SQLException {
        List<Envoi> envois = new ArrayList<>();
        String sql = "SELECT * FROM envoi ORDER BY date_envoi DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                envois.add(extractEnvoiFromResultSet(rs));
            }
        }
        return envois;
    }
    
    // READ - By Client
    public List<Envoi> findByClient(String numtel) throws SQLException {
        List<Envoi> envois = new ArrayList<>();
        String sql = "SELECT * FROM envoi WHERE numEnvoyeur = ? OR numRecepteur = ? ORDER BY date_envoi DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            pstmt.setString(2, numtel);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                envois.add(extractEnvoiFromResultSet(rs));
            }
        }
        return envois;
    }
    
    // READ - By Date
    public List<Envoi> findByDate(Date date) throws SQLException {
        List<Envoi> envois = new ArrayList<>();
        String sql = "SELECT * FROM envoi WHERE DATE(date_envoi) = ? ORDER BY date_envoi DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, new java.sql.Date(date.getTime()));
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                envois.add(extractEnvoiFromResultSet(rs));
            }
        }
        return envois;
    }
    
    // DELETE
    public boolean delete(String idEnv) throws SQLException {
        String sql = "DELETE FROM envoi WHERE idEnv = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idEnv);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // READ - By Client and Date Range (CORRIGÉ: utilise java.sql.Date)
    public List<Envoi> findByClientAndDateRange(String numtel, java.sql.Date startDate, java.sql.Date endDate, String role) throws SQLException {
        List<Envoi> envois = new ArrayList<>();
        String sql;
        
        if ("envoyeur".equals(role)) {
            sql = "SELECT * FROM envoi WHERE numEnvoyeur = ? AND DATE(date_envoi) BETWEEN ? AND ? ORDER BY date_envoi";
        } else {
            sql = "SELECT * FROM envoi WHERE numRecepteur = ? AND DATE(date_envoi) BETWEEN ? AND ? ORDER BY date_envoi";
        }
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, numtel);
            pstmt.setDate(2, startDate);
            pstmt.setDate(3, endDate);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                envois.add(extractEnvoiFromResultSet(rs));
            }
        }
        return envois;
    }
    
    private Envoi extractEnvoiFromResultSet(ResultSet rs) throws SQLException {
        Envoi envoi = new Envoi();
        envoi.setIdEnv(rs.getString("idEnv"));
        envoi.setNumEnvoyeur(rs.getString("numEnvoyeur"));
        envoi.setNumRecepteur(rs.getString("numRecepteur"));
        envoi.setMontant(rs.getInt("montant"));
        envoi.setDateEnvoi(rs.getTimestamp("date_envoi"));
        envoi.setPayerFraisRetrait(rs.getBoolean("payer_frais_retrait"));
        envoi.setRaison(rs.getString("raison"));
        envoi.setFraisEnvApplied(rs.getInt("frais_env_applied"));
        envoi.setFraisRetraitApplied(rs.getInt("frais_retrait_applied"));
        return envoi;
    }
}