/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.controller;


import src.util.EmailUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.PrintWriter;
/**
 *
 * @author Zoky_liva
 */

@WebServlet("/testEmail")
public class testEmail extends HttpServlet{
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            PrintWriter out = response.getWriter();
            String email = request.getParameter("email");
            
            out.println("<html><body>");
            out.println("<h2>Test d'envoi d'email</h2>");
            
            if (email != null && !email.isEmpty()) {
                out.println("<p>Envoi à: " + email + "</p>");
                EmailUtil.sendWelcomeEmail(email, "Test Client");
                out.println("<p style='color:green'>✅ Email envoyé! Vérifiez votre boîte de réception.</p>");
            } else {
                out.println("<p>Utilisez: /testEmail?email=votre@email.com</p>");
            }
            
            out.println("</body></html>");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
