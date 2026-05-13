/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.model.Envoi;
import src.model.Client;
import src.dao.EnvoiDAO;
import src.dao.ClientDAO;
import src.util.EmailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Zoky_liva
 */

@WebServlet("/envoi")
public class EnvoiController extends HttpServlet {
    private EnvoiDAO envoiDAO = new EnvoiDAO();
    private ClientDAO clientDAO = new ClientDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if (action == null || action.equals("list")) {
                listEnvois(request, response);
            } else if (action.equals("showForm")) {
                showForm(request, response);
            } else if (action.equals("delete")) {
                deleteEnvoi(request, response);
            } else {
                listEnvois(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if (action.equals("send")) {
                sendMoney(request, response);
            } else {
                listEnvois(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            try {
                showForm(request, response);
            } catch (Exception ex) {
                Logger.getLogger(EnvoiController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    private void listEnvois(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        List<Envoi> envois = envoiDAO.findAll();
        request.setAttribute("envois", envois);
        request.getRequestDispatcher("/WEB-INF/views/envoi/list.jsp").forward(request, response);
    }
    
    private void showForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        List<Client> clients = clientDAO.findAll();
        if (clients == null) {
            clients = new java.util.ArrayList<>();
        }
        request.setAttribute("clients", clients);
        request.getRequestDispatcher("/WEB-INF/views/envoi/form.jsp").forward(request, response);
    }
    
    private void sendMoney(HttpServletRequest request, HttpServletResponse response) 
        throws Exception {
    Envoi envoi = new Envoi();
    envoi.setNumEnvoyeur(request.getParameter("numEnvoyeur"));
    envoi.setNumRecepteur(request.getParameter("numRecepteur"));
    envoi.setMontant(Integer.parseInt(request.getParameter("montant")));
    envoi.setPayerFraisRetrait(request.getParameter("payerFraisRetrait") != null);
    envoi.setRaison(request.getParameter("raison"));
    
    // Effectuer l'envoi
    envoiDAO.insert(envoi);
    
    // Récupérer les clients pour les emails
    Client envoyeur = clientDAO.findById(envoi.getNumEnvoyeur());
    Client recepteur = clientDAO.findById(envoi.getNumRecepteur());
    
    // Envoyer les notifications par email (version améliorée)
    if (envoyeur != null && recepteur != null) {
        // Vérifier que les emails existent
        if (envoyeur.getMail() != null && !envoyeur.getMail().isEmpty()) {
            EmailUtil.sendEnvoiNotification(
                envoyeur.getMail(), envoyeur.getNom(),
                recepteur.getMail(), recepteur.getNom(),
                envoi.getMontant(),
                envoi.getTotalFrais()
            );
            System.out.println("✅ Notification envoyée à l'envoyeur: " + envoyeur.getMail());
        } else {
            System.err.println("⚠️ L'envoyeur n'a pas d'email: " + envoyeur.getNumtel());
        }
        
        if (recepteur.getMail() != null && !recepteur.getMail().isEmpty()) {
            System.out.println("✅ Notification envoyée au récepteur: " + recepteur.getMail());
        } else {
            System.err.println("⚠️ Le récepteur n'a pas d'email: " + recepteur.getNumtel());
        }
    } else {
        System.err.println("❌ Impossible d'envoyer les emails: client non trouvé");
    }
    
    response.sendRedirect(request.getContextPath() + "/envoi?action=list&success=1");
}
    
    private void deleteEnvoi(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        String idEnv = request.getParameter("idEnv");
        if (idEnv != null) {
            envoiDAO.delete(idEnv);
        }
        response.sendRedirect(request.getContextPath() + "/envoi?action=list");
    }
}