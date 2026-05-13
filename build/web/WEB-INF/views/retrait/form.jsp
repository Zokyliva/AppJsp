<%-- 
    Document   : form
    Created on : May 8, 2026, 6:04:21 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.model.Client" %>
<%
    List<Client> clients = (List<Client>) request.getAttribute("clients");
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="retraits"/>
</jsp:include>

<div class="content-wrapper">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-header card-header-custom">
                    <h4 class="mb-0"><i class="fas fa-money-bill-wave"></i> Effectuer un retrait</h4>
                </div>
                <div class="card-body">
                    <% if(request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <i class="fas fa-exclamation-triangle"></i> <%= request.getAttribute("error") %>
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    <% } %>
                    
                    <form action="${pageContext.request.contextPath}/retrait" method="POST">
                        <input type="hidden" name="action" value="withdraw">
                        
                        <div class="mb-3">
                            <label for="numtel" class="form-label">Numéro du client *</label>
                            <select class="form-select" id="numtel" name="numtel" required>
                                <option value="">Sélectionner un client</option>
                                <% for(Client c : clients) { %>
                                    <option value="<%= c.getNumtel() %>">
                                        <%= c.getNumtel() %> - <%= c.getNom() %> (Solde: <%= String.format("%,d", c.getSolde()) %> Ar)
                                    </option>
                                <% } %>
                            </select>
                        </div>
                        
                        <div class="mb-3">
                            <label for="montant" class="form-label">Montant à retirer (Ar) *</label>
                            <input type="number" class="form-control" id="montant" name="montant" 
                                   min="100" step="100" required>
                            <small class="text-muted">Des frais de retrait s'appliqueront selon le montant</small>
                        </div>
                        
                        <div class="mb-3">
                            <label for="idEnv" class="form-label">ID Envoi (optionnel)</label>
                            <input type="text" class="form-control" id="idEnv" name="idEnv" 
                                   placeholder="Si retrait d'un envoi spécifique">
                        </div>
                        
                        <div class="alert alert-info">
                            <i class="fas fa-info-circle"></i> 
                            <strong>Barème des frais de retrait:</strong><br>
                            - 0 - 50 000 Ar: 300 Ar<br>
                            - 50 001 - 100 000 Ar: 600 Ar<br>
                            - 100 001 - 500 000 Ar: 1200 Ar<br>
                            - 500 001 - 1 000 000 Ar: 2500 Ar<br>
                            - > 1 000 000 Ar: 5000 Ar
                        </div>
                        
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary-custom">
                                <i class="fas fa-money-bill-wave"></i> Effectuer le retrait
                            </button>
                            <a href="${pageContext.request.contextPath}/retrait?action=list" class="btn btn-secondary">
                                <i class="fas fa-times"></i> Annuler
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
