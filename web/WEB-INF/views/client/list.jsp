<%-- 
    Document   : list
    Created on : May 8, 2026, 6:00:59 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.model.Client" %>
<%
    List<Client> clients = (List<Client>) request.getAttribute("clients");
    String message = (String) request.getAttribute("message");
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="clients"/>
</jsp:include>

<div class="content-wrapper">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1>Gestion des Clients</h1>
        <a href="${pageContext.request.contextPath}/client?action=showForm" class="btn btn-primary-custom">
            <i class="fas fa-plus"></i> Nouveau Client
        </a>
    </div>
    
    <!-- Message de succès -->
    <% if(message != null) { %>
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            <i class="fas fa-check-circle"></i> <%= message %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    <% } %>
    
    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead class="table-header-custom">
                        <tr>
                            <th>Téléphone</th>
                            <th>Nom complet</th>
                            <th>Sexe</th>
                            <th>Âge</th>
                            <th>Solde (Ar)</th>
                            <th>Email</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if(clients != null && !clients.isEmpty()) { 
                            for(Client c : clients) { %>
                                <tr>
                                    <td><strong><%= c.getNumtel() %></strong></td>
                                    <td><%= c.getNom() %></td>
                                    <td>
                                        <% if("M".equals(c.getSexe())) { %>
                                            <span class="badge bg-primary"><i class="fas fa-mars"></i> Masculin</span>
                                        <% } else { %>
                                            <span class="badge bg-danger"><i class="fas fa-venus"></i> Féminin</span>
                                        <% } %>
                                    </td>
                                    <td><%= c.getAge() %> ans</td>
                                    <td class="fw-bold <%= c.getSolde() < 0 ? "text-danger" : "text-success" %>">
                                        <%= String.format("%,d", c.getSolde()) %>
                                    </td>
                                    <td><%= c.getMail() %></td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/client?action=edit&numtel=<%= c.getNumtel() %>" 
                                           class="btn btn-sm btn-warning" title="Modifier">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/client?action=view&numtel=<%= c.getNumtel() %>" 
                                           class="btn btn-sm btn-info" title="Voir détails">
                                            <i class="fas fa-eye"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/client?action=delete&numtel=<%= c.getNumtel() %>" 
                                           class="btn btn-sm btn-danger" 
                                           onclick="return confirm('Supprimer définitivement ce client ?')" 
                                           title="Supprimer">
                                            <i class="fas fa-trash"></i>
                                        </a>
                                        <div class="dropdown d-inline-block">
    <button class="btn btn-sm btn-primary dropdown-toggle" type="button" data-bs-toggle="dropdown" title="Générer PDF">
        <i class="fas fa-file-pdf"></i>
    </button>
    <ul class="dropdown-menu">
        <!-- Ajoutez l'année de vos transactions -->
        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/pdf?numtel=<%= c.getNumtel() %>&mois=2025-01">Janvier 2025</a></li>
        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/pdf?numtel=<%= c.getNumtel() %>&mois=2025-02">Février 2025</a></li>
        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/pdf?numtel=<%= c.getNumtel() %>&mois=2025-03">Mars 2025</a></li>
        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/pdf?numtel=<%= c.getNumtel() %>&mois=2025-04">Avril 2025</a></li>
        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/pdf?numtel=<%= c.getNumtel() %>&mois=2025-05">Mai 2025</a></li>
        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/pdf?numtel=<%= c.getNumtel() %>&mois=2025-06">Juin 2025</a></li>
        <li><hr class="dropdown-divider"></li>
        <li><a class="dropdown-item" href="#" onclick="genererPDFPerso('<%= c.getNumtel() %>')">📅 Choisir un mois...</a></li>
    </ul>
</div>

<script>
function genererPDFPerso(numtel) {
    var mois = prompt("Entrez le mois (format: YYYY-MM)", "2025-01");
    if (mois && mois.match(/^\d{4}-\d{2}$/)) {
        window.location.href = "${pageContext.request.contextPath}/pdf?numtel=" + numtel + "&mois=" + mois;
    } else if (mois) {
        alert("Format invalide. Utilisez YYYY-MM (ex: 2025-01)");
    }
}
</script>
                                     </td>
                                </tr>
                        <%  } 
                        } else { %>
                            <tr>
                                <td colspan="7" class="text-center text-muted py-4">
                                    <i class="fas fa-users fa-3x mb-2 d-block"></i>
                                    Aucun client enregistré. Cliquez sur "Nouveau Client" pour ajouter.
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
