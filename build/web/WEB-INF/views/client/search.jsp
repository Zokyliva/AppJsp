<%-- 
    Document   : search
    Created on : May 8, 2026, 6:01:18 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.model.Client" %>
<%
    List<Client> results = (List<Client>) request.getAttribute("results");
    String keyword = (String) request.getAttribute("keyword");
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="clients"/>
</jsp:include>

<div class="content-wrapper">
    <h1 class="mb-4">Recherche de clients</h1>
    
    <div class="card shadow-sm mb-4">
        <div class="card-body">
            <form method="GET" action="${pageContext.request.contextPath}/search" class="row g-3">
                <div class="col-md-10">
                    <input type="text" class="form-control form-control-lg" name="keyword" 
                           placeholder="Rechercher par nom, téléphone ou email..." 
                           value="<%= keyword != null ? keyword : "" %>">
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary-custom w-100">
                        <i class="fas fa-search"></i> Rechercher
                    </button>
                </div>
            </form>
        </div>
    </div>
    
    <% if(keyword != null && keyword.trim().length() > 0) { %>
        <div class="card shadow-sm">
            <div class="card-header card-header-custom">
                <h5 class="mb-0">
                    Résultats pour "<%= keyword %>"
                    <span class="badge bg-secondary float-end"><%= results != null ? results.size() : 0 %> client(s)</span>
                </h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead class="table-header-custom">
                            <tr>
                                <th>Téléphone</th>
                                <th>Nom</th>
                                <th>Sexe</th>
                                <th>Âge</th>
                                <th>Solde</th>
                                <th>Email</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if(results != null && !results.isEmpty()) { 
                                for(Client c : results) { %>
                                    <tr>
                                        <td><strong><%= c.getNumtel() %></strong></td>
                                        <td><%= c.getNom() %></td>
                                        <td><%= c.getSexeLibelle() %></td>
                                        <td><%= c.getAge() %> ans</td>
                                        <td class="fw-bold"><%= String.format("%,d", c.getSolde()) %> Ar</td>
                                        <td><%= c.getMail() %></td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/client?action=edit&numtel=<%= c.getNumtel() %>" 
                                               class="btn btn-sm btn-warning">
                                                <i class="fas fa-edit"></i>
                                            </a>
                                            <a href="${pageContext.request.contextPath}/client?action=view&numtel=<%= c.getNumtel() %>" 
                                               class="btn btn-sm btn-info">
                                                <i class="fas fa-eye"></i>
                                            </a>
                                        </td>
                                    </tr>
                            <%  } 
                            } else { %>
                                <tr>
                                    <td colspan="7" class="text-center text-muted py-4">
                                        <i class="fas fa-search fa-3x mb-2 d-block"></i>
                                        Aucun client trouvé pour "<%= keyword %>"
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    <% } %>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
