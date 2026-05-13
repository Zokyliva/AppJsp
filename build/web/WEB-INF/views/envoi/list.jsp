<%-- 
    Document   : list
    Created on : May 8, 2026, 6:03:44 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.text.*, src.model.Envoi" %>
<%
    List<Envoi> envois = (List<Envoi>) request.getAttribute("envois");
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="envois"/>
</jsp:include>

<div class="content-wrapper">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1>Historique des Envois</h1>
        <a href="${pageContext.request.contextPath}/envoi?action=showForm" class="btn btn-primary-custom">
            <i class="fas fa-paper-plane"></i> Nouvel Envoi
        </a>
    </div>
    
    <% if(request.getParameter("success") != null) { %>
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            <i class="fas fa-check-circle"></i> Envoi effectué avec succès! Les notifications ont été envoyées par email.
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    <% } %>
    
    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead class="table-header-custom">
                        <tr>
                            <th>ID</th>
                            <th>Date</th>
                            <th>Envoyeur</th>
                            <th>Récepteur</th>
                            <th>Montant</th>
                            <th>Frais</th>
                            <th>Raison</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if(envois != null && !envois.isEmpty()) { 
                            for(Envoi e : envois) { %>
                                <tr>
                                    <td><small><%= e.getIdEnv().substring(0, 8) %>...</small></td>
                                    <td><%= sdf.format(e.getDateEnvoi()) %></td>
                                    <td><%= e.getNumEnvoyeur() %></td>
                                    <td><%= e.getNumRecepteur() %></td>
                                    <td class="fw-bold"><%= String.format("%,d", e.getMontant()) %> Ar</td>
                                    <td><%= String.format("%,d", e.getTotalFrais()) %> Ar</td>
                                    <td><%= e.getRaison() != null ? e.getRaison() : "-" %></td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/envoi?action=delete&idEnv=<%= e.getIdEnv() %>" 
                                           class="btn btn-sm btn-danger-custom"
                                           onclick="return confirm('Annuler cet envoi ?')">
                                            <i class="fas fa-times"></i>
                                        </a>
                                    </td>
                                </tr>
                        <%  } 
                        } else { %>
                            <tr>
                                <td colspan="8" class="text-center">Aucun envoi effectué</td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
