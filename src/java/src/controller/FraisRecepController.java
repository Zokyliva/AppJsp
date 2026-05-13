/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.model.FraisRecep;
import src.dao.FraisRecepDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
@WebServlet("/fraisRecep")
public class FraisRecepController extends HttpServlet {
    private FraisRecepDAO fraisRecepDAO = new FraisRecepDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if (action == null || action.equals("list")) {
                listFrais(request, response);
            } else if (action.equals("showForm")) {
                showForm(request, response);
            } else if (action.equals("edit")) {
                showEditForm(request, response);
            } else if (action.equals("delete")) {
                deleteFrais(request, response);
            } else {
                listFrais(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if (action.equals("insert")) {
                insertFrais(request, response);
            } else if (action.equals("update")) {
                updateFrais(request, response);
            } else {
                listFrais(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    
    private void listFrais(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        List<FraisRecep> fraisList = fraisRecepDAO.findAll();
        request.setAttribute("fraisList", fraisList);
        request.getRequestDispatcher("/WEB-INF/views/fraisRecep/list.jsp").forward(request, response);
    }
    
    private void showForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/fraisRecep/form.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        String idRec = request.getParameter("idRec");
        FraisRecep frais = fraisRecepDAO.findById(idRec);
        request.setAttribute("frais", frais);
        request.getRequestDispatcher("/WEB-INF/views/fraisRecep/form.jsp").forward(request, response);
    }
    
    private void insertFrais(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        FraisRecep frais = extractFromRequest(request);
        fraisRecepDAO.insert(frais);
        response.sendRedirect(request.getContextPath() + "/fraisRecep?action=list");
    }
    
    private void updateFrais(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        FraisRecep frais = extractFromRequest(request);
        fraisRecepDAO.update(frais);
        response.sendRedirect(request.getContextPath() + "/fraisRecep?action=list");
    }
    
    private void deleteFrais(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        String idRec = request.getParameter("idRec");
        fraisRecepDAO.delete(idRec);
        response.sendRedirect(request.getContextPath() + "/fraisRecep?action=list");
    }
    
    private FraisRecep extractFromRequest(HttpServletRequest request) {
        return new FraisRecep(
            request.getParameter("idRec"),
            Integer.parseInt(request.getParameter("montant1")),
            Integer.parseInt(request.getParameter("montant2")),
            Integer.parseInt(request.getParameter("fraisRec"))
        );
    }
}
