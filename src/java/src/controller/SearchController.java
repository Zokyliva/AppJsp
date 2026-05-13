/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.model.Client;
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
@WebServlet("/search")
public class SearchController extends HttpServlet {
    private ClientDAO clientDAO = new ClientDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        
        try {
            if (keyword != null && !keyword.trim().isEmpty()) {
                List<Client> results = clientDAO.search(keyword);
                request.setAttribute("results", results);
                request.setAttribute("keyword", keyword);
            }
            request.getRequestDispatcher("./WEB-INF/views/client/search.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
