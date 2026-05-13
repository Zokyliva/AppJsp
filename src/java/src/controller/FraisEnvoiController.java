/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.model.FraisEnvoi;
import src.dao.FraisEnvoiDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
@WebServlet("/fraisEnvoi")
public class FraisEnvoiController extends HttpServlet {
    private FraisEnvoiDAO fraisEnvoiDAO = new FraisEnvoiDAO();
    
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
        List<FraisEnvoi> fraisList = fraisEnvoiDAO.findAll();
        request.setAttribute("fraisList", fraisList);
        request.getRequestDispatcher("/WEB-INF/views/fraisEnvoi/list.jsp").forward(request, response);
    }
    
    private void showForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/fraisEnvoi/form.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        String idEnv = request.getParameter("idEnv");
        FraisEnvoi frais = fraisEnvoiDAO.findById(idEnv);
        request.setAttribute("frais", frais);
        request.getRequestDispatcher("/WEB-INF/views/fraisEnvoi/form.jsp").forward(request, response);
    }
    
    private void insertFrais(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        FraisEnvoi frais = extractFromRequest(request);
        fraisEnvoiDAO.insert(frais);
        response.sendRedirect(request.getContextPath() + "/fraisEnvoi?action=list");
    }
    
    private void updateFrais(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        FraisEnvoi frais = extractFromRequest(request);
        fraisEnvoiDAO.update(frais);
        response.sendRedirect(request.getContextPath() + "/fraisEnvoi?action=list");
    }
    
    private void deleteFrais(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        String idEnv = request.getParameter("idEnv");
        fraisEnvoiDAO.delete(idEnv);
        response.sendRedirect(request.getContextPath() + "/fraisEnvoi?action=list");
    }
    
    private FraisEnvoi extractFromRequest(HttpServletRequest request) {
        return new FraisEnvoi(
            request.getParameter("idEnv"),
            Integer.parseInt(request.getParameter("montant1")),
            Integer.parseInt(request.getParameter("montant2")),
            Integer.parseInt(request.getParameter("fraisEnv"))
        );
    }
}
