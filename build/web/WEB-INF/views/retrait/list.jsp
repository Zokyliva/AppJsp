<%-- 
    Document   : list
    Created on : May 8, 2026, 6:04:11 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.text.*, src.model.Retrait" %>
<%
    List<Retrait> retraits = (List<Retrait>) request.getAttribute("retraits");
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="retraits"/>
</jsp:include>

<div class="content-wrapper">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1>Historique des Retraits</h1>
        <a href="${pageContext.request.contextPath}/retrait?action=showForm" class="btn btn-primary-custom">
            <i class="fas fa-plus"></i> Nouveau Retrait
        </a>
    </div>
    
    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead class="table-header-custom">
                        <tr>
                            <th>ID</th>
                            <th>Date</th>
                            <th>Client</th>
                            <th>Montant retiré</th>
                            <th>Frais</th>
                            <th>Total débité</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if(retraits != null && !retraits.isEmpty()) { 
                            for(Retrait r : retraits) { 
                                int total = r.getMontant() + r.getFraisRetraitPaye();
                        %>
                            <tr>
                                <td><small><%= r.getIdRet().substring(0, 8) %>...</small></td>
                                <td><%= sdf.format(r.getDateRetrait()) %></td>
                                <td><%= r.getNumtel() %></td>
                                <td class="fw-bold text-danger"><%= String.format("%,d", r.getMontant()) %> Ar</td>
                                <td><%= String.format("%,d", r.getFraisRetraitPaye()) %> Ar</td>
                                <td class="fw-bold"><%= String.format("%,d", total) %> Ar</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/retrait?action=delete&idRet=<%= r.getIdRet() %>" 
                                       class="btn btn-sm btn-danger-custom"
                                       onclick="return confirm('Annuler ce retrait ?')">
                                        <i class="fas fa-times"></i>
                                    </a>
                                </td>
                            </tr>
                        <%  } 
                        } else { %>
                            <tr>
                                <td colspan="7" class="text-center">Aucun retrait effectué</td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
