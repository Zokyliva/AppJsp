<%-- 
    Document   : list
    Created on : May 8, 2026, 6:01:56 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.model.FraisEnvoi" %>
<%
    List<FraisEnvoi> fraisList = (List<FraisEnvoi>) request.getAttribute("fraisList");
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="frais"/>
</jsp:include>

<div class="content-wrapper">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1>Gestion des Frais d'Envoi</h1>
        <a href="${pageContext.request.contextPath}/fraisEnvoi?action=showForm" class="btn btn-primary-custom">
            <i class="fas fa-plus"></i> Nouveau Barème
        </a>
    </div>
    
    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead class="table-header-custom">
                        <tr>
                            <th>ID</th>
                            <th>Tranche (Ar)</th>
                            <th>Frais d'envoi (Ar)</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if(fraisList != null && !fraisList.isEmpty()) { 
                            for(FraisEnvoi f : fraisList) { %>
                                <tr>
                                    <td><%= f.getIdEnv() %></td>
                                    <td><%= f.getTranche() %></td>
                                    <td><%= String.format("%,d", f.getFraisEnv()) %> Ar</td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/fraisEnvoi?action=edit&idEnv=<%= f.getIdEnv() %>" 
                                           class="btn btn-sm btn-warning">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/fraisEnvoi?action=delete&idEnv=<%= f.getIdEnv() %>" 
                                           class="btn btn-sm btn-danger-custom"
                                           onclick="return confirm('Supprimer ce barème ?')">
                                            <i class="fas fa-trash"></i>
                                        </a>
                                    </td>
                                </tr>
                        <%  } 
                        } else { %>
                            <tr>
                                <td colspan="4" class="text-center">Aucun barème de frais trouvé</td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
