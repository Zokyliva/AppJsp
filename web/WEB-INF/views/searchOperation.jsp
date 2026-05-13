<%-- 
    Document   : searchOperation
    Created on : May 8, 2026, 6:07:21 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.text.*, src.model.Operation" %>
<%
    List<Operation> operations = (List<Operation>) request.getAttribute("operations");
    String searchDate = (String) request.getAttribute("searchDate");
    Integer totalEnvois = (Integer) request.getAttribute("totalEnvois");
    Integer totalRetraits = (Integer) request.getAttribute("totalRetraits");
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    
    if (totalEnvois == null) totalEnvois = 0;
    if (totalRetraits == null) totalRetraits = 0;
    int totalOperations = totalEnvois + totalRetraits;
%>
<jsp:include page="shared/header.jsp">
    <jsp:param name="page" value="search"/>
</jsp:include>

<div class="content-wrapper">
    <h1 class="mb-4">Recherche d'opérations par date</h1>
    
    <div class="card shadow-sm mb-4">
        <div class="card-body">
            <form method="GET" action="${pageContext.request.contextPath}/searchOperation" class="row g-3">
                <div class="col-md-10">
                    <input type="date" class="form-control form-control-lg" name="date" 
                           value="<%= searchDate != null ? searchDate : "" %>" required>
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary-custom w-100">
                        <i class="fas fa-search"></i> Rechercher
                    </button>
                </div>
            </form>
        </div>
    </div>
    
    <% if(searchDate != null) { %>
        <!-- Statistiques -->
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body text-center">
                        <h6 class="text-muted">Total Opérations</h6>
                        <h2 class="mb-0"><%= totalOperations %></h2>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body text-center">
                        <h6 class="text-muted">Envois</h6>
                        <h2 class="mb-0 text-primary"><%= totalEnvois %></h2>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body text-center">
                        <h6 class="text-muted">Retraits</h6>
                        <h2 class="mb-0 text-warning"><%= totalRetraits %></h2>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="card shadow-sm">
            <div class="card-header card-header-custom">
                <h5 class="mb-0">
                    <i class="fas fa-list"></i> Opérations du <%= searchDate %>
                    <span class="badge bg-secondary float-end"><%= totalOperations %> transaction(s)</span>
                </h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead class="table-header-custom">
                            <tr>
                                <th>Date/Heure</th>
                                <th>Type</th>
                                <th>ID Transaction</th>
                                <th>Source</th>
                                <th>Destination</th>
                                <th>Montant (Ar)</th>
                                <th>Frais (Ar)</th>
                                <th>Raison</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if(operations != null && !operations.isEmpty()) { 
                                for(Operation op : operations) { %>
                                    <tr>
                                        <td><%= sdf.format(op.getDate()) %></td>
                                        <td><%= op.getTypeBadge() %></td>
                                        <td><small><%= op.getIdTransaction().substring(0, 8) %>...</small></td>
                                        <td><%= op.getNumSource() %></td>
                                        <td><%= op.getNumDestination() != null ? op.getNumDestination() : "-" %></td>
                                        <td class="fw-bold <%= "RETRAIT".equals(op.getType()) ? "text-danger" : "text-success" %>">
                                            <%= op.getMontantFormate() %>
                                        </td>
                                        <td><%= op.getFraisFormate() %></td>
                                        <td><%= op.getRaison() != null ? op.getRaison() : "-" %></td>
                                    </tr>
                            <%  } 
                            } else { %>
                                <tr>
                                    <td colspan="8" class="text-center text-muted py-4">
                                        <i class="fas fa-calendar-times fa-2x mb-2 d-block"></i>
                                        Aucune opération trouvée le <%= searchDate %>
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