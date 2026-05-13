/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.model.Retrait;
import src.model.Client;
import src.dao.RetraitDAO;
import src.dao.ClientDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
@WebServlet("/retrait")
public class RetraitController extends HttpServlet {
    private RetraitDAO retraitDAO = new RetraitDAO();
    private ClientDAO clientDAO = new ClientDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if (action == null || action.equals("list")) {
                listRetraits(request, response);
            } else if (action.equals("showForm")) {
                showForm(request, response);
            } else if (action.equals("delete")) {
                deleteRetrait(request, response);
            } else {
                listRetraits(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            String action = request.getParameter("action");
            if (action.equals("withdraw")) {
                withdrawMoney(request, response);
            } else {
                listRetraits(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            try {
                showForm(request, response);
            } catch (Exception ex) {
                throw new ServletException(ex);
            }
        }
    }
    
    private void listRetraits(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        List<Retrait> retraits = retraitDAO.findAll();
        request.setAttribute("retraits", retraits);
        request.getRequestDispatcher("./WEB-INF/views/retrait/list.jsp").forward(request, response);
    }
    
    private void showForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        List<Client> clients = clientDAO.findAll();
        request.setAttribute("clients", clients);
        request.getRequestDispatcher("./WEB-INF/views/retrait/form.jsp").forward(request, response);
    }
    
    private void withdrawMoney(HttpServletRequest request, HttpServletResponse response) 
        throws Exception {
    Retrait retrait = new Retrait();
    retrait.setNumtel(request.getParameter("numtel"));
    retrait.setMontant(Integer.parseInt(request.getParameter("montant")));
    
    // Gérer idEnv: si vide ou null, mettre null
    String idEnv = request.getParameter("idEnv");
    if (idEnv != null && idEnv.trim().isEmpty()) {
        idEnv = null;
    }
    retrait.setIdEnv(idEnv);
    
    retraitDAO.insert(retrait);
    response.sendRedirect(request.getContextPath() + "/retrait?action=list&success=1");
}
    
    private void deleteRetrait(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        String idRet = request.getParameter("idRet");
        retraitDAO.delete(idRet);
        response.sendRedirect(request.getContextPath() + "/retrait?action=list");
    }
}
