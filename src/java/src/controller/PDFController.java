/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;

import src.model.Client;
import src.model.Operation;
import src.model.Envoi;
import src.model.Retrait;
import src.dao.ClientDAO;
import src.dao.EnvoiDAO;
import src.dao.RetraitDAO;
import src.util.PDFGenerator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
@WebServlet("/pdf")
public class PDFController extends HttpServlet {
    private ClientDAO clientDAO = new ClientDAO();
    private EnvoiDAO envoiDAO = new EnvoiDAO();
    private RetraitDAO retraitDAO = new RetraitDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String numtel = request.getParameter("numtel");
        String mois = request.getParameter("mois");
        
        try {
            Client client = clientDAO.findById(numtel);
            if (client == null) {
                response.sendError(404, "Client non trouvé");
                return;
            }
            
            // Récupérer les opérations pour le mois
            List<Operation> operations = getOperationsForClient(client, mois);
            
            // Calculer les totaux
            int totalDebit = 0;
            int totalCredit = 0;
            
            for (Operation op : operations) {
                totalDebit += op.getDebit();
                totalCredit += op.getCredit();
            }
            
            // Générer le PDF
            PDFGenerator.generateReleve(client, operations, totalDebit, totalCredit, mois, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Erreur lors de la génération du PDF: " + e.getMessage());
        }
    }
    
    private List<Operation> getOperationsForClient(Client client, String mois) throws Exception {
    List<Operation> operations = new ArrayList<>();
    
    // Parser le mois (format: YYYY-MM)
    String[] parts = mois.split("-");
    int year = Integer.parseInt(parts[0]);
    int month = Integer.parseInt(parts[1]);
    
    // Créer la date de début (premier jour du mois)
    java.sql.Date sqlStartDate = java.sql.Date.valueOf(year + "-" + String.format("%02d", month) + "-01");
    
    // Créer la date de fin (dernier jour du mois)
    Calendar cal = Calendar.getInstance();
    cal.set(year, month - 1, 1);
    int lastDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
    java.sql.Date sqlEndDate = java.sql.Date.valueOf(year + "-" + String.format("%02d", month) + "-" + lastDay);
    
    System.out.println("=== GÉNÉRATION PDF ===");
    System.out.println("Client: " + client.getNumtel());
    System.out.println("Mois demandé: " + mois);
    System.out.println("Date début: " + sqlStartDate);
    System.out.println("Date fin: " + sqlEndDate);
    
    // 1. Récupérer les envois comme envoyeur (DÉBIT)
    List<Envoi> envoisEnvoyes = envoiDAO.findByClientAndDateRange(client.getNumtel(), sqlStartDate, sqlEndDate, "envoyeur");
    System.out.println("Envois envoyés trouvés: " + envoisEnvoyes.size());
    
    for (Envoi e : envoisEnvoyes) {
        Operation op = new Operation();
        op.setDate(e.getDateEnvoi());
        op.setRaison("Envoi à " + e.getNumRecepteur() + " - " + (e.getRaison() != null ? e.getRaison() : ""));
        op.setDebit(e.getMontant() + e.getTotalFrais());
        op.setCredit(0);
        operations.add(op);
        System.out.println("  - Envoi: " + e.getMontant() + " Ar vers " + e.getNumRecepteur() + " le " + e.getDateEnvoi());
    }
    
    // 2. Récupérer les envois comme récepteur (CRÉDIT)
    List<Envoi> envoisRecus = envoiDAO.findByClientAndDateRange(client.getNumtel(), sqlStartDate, sqlEndDate, "recepteur");
    System.out.println("Envois reçus trouvés: " + envoisRecus.size());
    
    for (Envoi e : envoisRecus) {
        Operation op = new Operation();
        op.setDate(e.getDateEnvoi());
        op.setRaison("Réception de " + e.getNumEnvoyeur() + " - " + (e.getRaison() != null ? e.getRaison() : ""));
        op.setDebit(0);
        op.setCredit(e.getMontant());
        operations.add(op);
        System.out.println("  - Réception: " + e.getMontant() + " Ar de " + e.getNumEnvoyeur() + " le " + e.getDateEnvoi());
    }
    
    // 3. Récupérer les retraits (DÉBIT)
    List<Retrait> retraits = retraitDAO.findByClientAndDateRange(client.getNumtel(), sqlStartDate, sqlEndDate);
    System.out.println("Retraits trouvés: " + retraits.size());
    
    for (Retrait r : retraits) {
        Operation op = new Operation();
        op.setDate(r.getDateRetrait());
        op.setRaison("Retrait d'argent");
        op.setDebit(r.getMontant() + r.getFraisRetraitPaye());
        op.setCredit(0);
        operations.add(op);
        System.out.println("  - Retrait: " + r.getMontant() + " Ar le " + r.getDateRetrait());
    }
    
    System.out.println("Total opérations: " + operations.size());
    
    // Trier par date (plus ancien au plus récent)
    operations.sort((o1, o2) -> o1.getDate().compareTo(o2.getDate()));
    
    return operations;
}
}
