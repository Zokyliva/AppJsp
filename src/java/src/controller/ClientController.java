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
@WebServlet("/client")
public class ClientController extends HttpServlet {
    private ClientDAO clientDAO = new ClientDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if (action == null || action.equals("list")) {
                listClients(request, response);
            } else if (action.equals("showForm")) {
                showForm(request, response);
            } else if (action.equals("edit")) {
                showEditForm(request, response);
            } else if (action.equals("delete")) {
                deleteClient(request, response);
            } else if (action.equals("view")) {
                viewClient(request, response);
            } else {
                listClients(request, response);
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
                insertClient(request, response);
            } else if (action.equals("update")) {
                updateClient(request, response);
            } else {
                listClients(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    
    private void listClients(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        List<Client> clients = clientDAO.findAll();
        request.setAttribute("clients", clients);
        request.getRequestDispatcher("./WEB-INF/views/client/list.jsp").forward(request, response);
    }
    
    private void showForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("./WEB-INF/views/client/form.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        String numtel = request.getParameter("numtel");
        Client client = clientDAO.findById(numtel);
        request.setAttribute("client", client);
        request.getRequestDispatcher("./WEB-INF/views/client/form.jsp").forward(request, response);
    }
    
    private void insertClient(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        Client client = extractClientFromRequest(request);
        clientDAO.insert(client);
        response.sendRedirect(request.getContextPath() + "/client?action=list");
    }
    
    private void updateClient(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        Client client = extractClientFromRequest(request);
        clientDAO.update(client);
        response.sendRedirect(request.getContextPath() + "/client?action=list");
    }
    
    private void deleteClient(HttpServletRequest request, HttpServletResponse response) 
            throws Exception {
        String numtel = request.getParameter("numtel");
        clientDAO.delete(numtel);
        response.sendRedirect(request.getContextPath() + "/client?action=list");
    }
    
    private void viewClient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, Exception {
        String numtel = request.getParameter("numtel");
        Client client = clientDAO.findById(numtel);
        request.setAttribute("client", client);
        request.getRequestDispatcher("./WEB-INF/views/client/view.jsp").forward(request, response);
    }
    
    private Client extractClientFromRequest(HttpServletRequest request) {
        Client client = new Client();
        client.setNumtel(request.getParameter("numtel"));
        client.setNom(request.getParameter("nom"));
        client.setSexe(request.getParameter("sexe"));
        client.setAge(Integer.parseInt(request.getParameter("age")));
        client.setSolde(Integer.parseInt(request.getParameter("solde")));
        client.setMail(request.getParameter("mail"));
        return client;
    }
}
