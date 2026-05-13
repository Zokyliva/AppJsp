/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.dao.EnvoiDAO;
import src.dao.RetraitDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
@WebServlet("/testOps")
public class test extends HttpServlet{
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            PrintWriter out = response.getWriter();
            String numtel = request.getParameter("numtel");
            
            if (numtel == null) numtel = "0341234567";
            
            EnvoiDAO envoiDAO = new EnvoiDAO();
            RetraitDAO retraitDAO = new RetraitDAO();
            
            Date start = Date.valueOf("2024-01-01");
            Date end = Date.valueOf("2027-12-31");
            
            out.println("<html><body>");
            out.println("<h2>Test pour client: " + numtel + "</h2>");
            
            List<src.model.Envoi> envoisEnvoyes = envoiDAO.findByClientAndDateRange(numtel, start, end, "envoyeur");
            out.println("<h3>Envois envoyés: " + envoisEnvoyes.size() + "</h3>");
            for (src.model.Envoi e : envoisEnvoyes) {
                out.println("- " + e.getMontant() + " Ar à " + e.getNumRecepteur() + " le " + e.getDateEnvoi() + "<br>");
            }
            
            List<src.model.Envoi> envoisRecus = envoiDAO.findByClientAndDateRange(numtel, start, end, "recepteur");
            out.println("<h3>Envois reçus: " + envoisRecus.size() + "</h3>");
            
            out.println("</body></html>");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
