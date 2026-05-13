/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.model.Envoi;
import src.model.Retrait;
import src.model.Operation;
import src.dao.EnvoiDAO;
import src.dao.RetraitDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */

@WebServlet("/searchOperation")
public class SearchOperationController extends HttpServlet {
    private EnvoiDAO envoiDAO = new EnvoiDAO();
    private RetraitDAO retraitDAO = new RetraitDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String dateStr = request.getParameter("date");
        
        try {
            if (dateStr != null && !dateStr.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(dateStr);
                java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                
                // Récupérer les envois
                List<Envoi> envois = envoiDAO.findByDate(sqlDate);
                // Récupérer les retraits
                List<Retrait> retraits = retraitDAO.findByDate(sqlDate);
                
                // Fusionner dans une liste d'Operations
                List<Operation> operations = new ArrayList<>();
                
                // Ajouter les envois
                for (Envoi e : envois) {
                    operations.add(new Operation(e));
                }
                
                // Ajouter les retraits
                for (Retrait r : retraits) {
                    operations.add(new Operation(r));
                }
                
                // Trier par date (du plus récent au plus ancien)
                Collections.sort(operations, new Comparator<Operation>() {
                    @Override
                    public int compare(Operation o1, Operation o2) {
                        return o2.getDate().compareTo(o1.getDate());
                    }
                });
                
                request.setAttribute("operations", operations);
                request.setAttribute("searchDate", dateStr);
                request.setAttribute("totalEnvois", envois.size());
                request.setAttribute("totalRetraits", retraits.size());
            }
            request.getRequestDispatcher("/WEB-INF/views/searchOperation.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
}
