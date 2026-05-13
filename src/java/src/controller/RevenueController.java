/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.dao.RevenueDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;;
/**
 *
 * @author Zoky_liva
 */
@WebServlet("/revenue")
public class RevenueController extends HttpServlet {
    private RevenueDAO revenueDAO = new RevenueDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            
            Map<String, Object> revenue = new HashMap<>();
            
            if (startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
                // Recette par période
                revenue = revenueDAO.getRevenueByPeriod(startDate, endDate);
                request.setAttribute("startDate", startDate);
                request.setAttribute("endDate", endDate);
                request.setAttribute("periode", "Du " + startDate + " au " + endDate);
            } else {
                // Recette totale
                revenue = revenueDAO.getTotalRevenue();
                request.setAttribute("periode", "Toutes périodes confondues");
            }
            
            request.setAttribute("revenue", revenue);
            request.getRequestDispatcher("/WEB-INF/views/revenue.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
}
