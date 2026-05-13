<%-- 
    Document   : form
    Created on : May 8, 2026, 6:03:51 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.model.Client" %>
<%
    List<Client> clients = (List<Client>) request.getAttribute("clients");
    if (clients == null) {
        clients = new ArrayList<>();
    }
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="envois"/>
</jsp:include>

<div class="content-wrapper">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow-sm">
                <div class="card-header card-header-custom">
                    <h4 class="mb-0"><i class="fas fa-paper-plane"></i> Effectuer un envoi d'argent</h4>
                </div>
                <div class="card-body">
                    <% if(request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <i class="fas fa-exclamation-triangle"></i> <%= request.getAttribute("error") %>
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    <% } %>
                    
                    <form action="${pageContext.request.contextPath}/envoi" method="POST">
                        <input type="hidden" name="action" value="send">
                        
                        <div class="mb-3">
                            <label for="numEnvoyeur" class="form-label">Numéro de l'envoyeur *</label>
                            <select class="form-select" id="numEnvoyeur" name="numEnvoyeur" required>
                                <option value="">Sélectionner un client</option>
                                <% if(!clients.isEmpty()) {
                                    for(Client c : clients) { %>
                                        <option value="<%= c.getNumtel() %>">
                                            <%= c.getNumtel() %> - <%= c.getNom() %> (Solde: <%= String.format("%,d", c.getSolde()) %> Ar)
                                        </option>
                                <%  }
                                } else { %>
                                    <option value="" disabled>Aucun client disponible - Veuillez d'abord créer un client</option>
                                <% } %>
                            </select>
                        </div>
                        
                        <div class="mb-3">
                            <label for="numRecepteur" class="form-label">Numéro du récepteur *</label>
                            <select class="form-select" id="numRecepteur" name="numRecepteur" required>
                                <option value="">Sélectionner un client</option>
                                <% if(!clients.isEmpty()) {
                                    for(Client c : clients) { %>
                                        <option value="<%= c.getNumtel() %>"><%= c.getNumtel() %> - <%= c.getNom() %></option>
                                <%  }
                                } else { %>
                                    <option value="" disabled>Aucun client disponible</option>
                                <% } %>
                            </select>
                        </div>
                        
                        <div class="mb-3">
                            <label for="montant" class="form-label">Montant à envoyer (Ar) *</label>
                            <input type="number" class="form-control" id="montant" name="montant" 
                                   min="100" step="100" required>
                            <small class="text-muted">Montant minimum: 100 Ar</small>
                        </div>
                        
                        <div class="mb-3">
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="payerFraisRetrait" name="payerFraisRetrait">
                                <label class="form-check-label" for="payerFraisRetrait">
                                    Payer les frais de retrait pour le récepteur
                                </label>
                            </div>
                        </div>
                        
                        <div class="mb-3">
                            <label for="raison" class="form-label">Raison du transfert</label>
                            <textarea class="form-control" id="raison" name="raison" rows="3" 
                                      placeholder="Motif de l'envoi..."></textarea>
                        </div>
                        
                        <div class="alert alert-info">
                            <i class="fas fa-info-circle"></i> 
                            <strong>Information:</strong> Les frais d'envoi seront calculés automatiquement selon le montant.
                            Une notification sera envoyée par email aux deux parties.
                        </div>
                        
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary-custom" <%= clients.isEmpty() ? "disabled" : "" %>>
                                <i class="fas fa-paper-plane"></i> Envoyer l'argent
                            </button>
                            <a href="${pageContext.request.contextPath}/envoi?action=list" class="btn btn-secondary">
                                <i class="fas fa-times"></i> Annuler
                            </a>
                        </div>
                    </form>
                </div>
            </div>
            
            <!-- Aperçu des frais -->
            <div class="card mt-3 shadow-sm">
                <div class="card-header">
                    <h5 class="mb-0"><i class="fas fa-calculator"></i> Barème des frais</h5>
                </div>
                <div class="card-body">
                    <div class="row">
                        <div class="col-md-6">
                            <h6>Frais d'envoi:</h6>
                            <ul class="list-unstyled">
                                <li>0 - 50 000 Ar: 500 Ar</li>
                                <li>50 001 - 100 000 Ar: 1000 Ar</li>
                                <li>100 001 - 500 000 Ar: 2000 Ar</li>
                                <li>500 001 - 1 000 000 Ar: 4000 Ar</li>
                                <li>> 1 000 000 Ar: 8000 Ar</li>
                            </ul>
                        </div>
                        <div class="col-md-6">
                            <h6>Frais de réception:</h6>
                            <ul class="list-unstyled">
                                <li>0 - 50 000 Ar: 300 Ar</li>
                                <li>50 001 - 100 000 Ar: 600 Ar</li>
                                <li>100 001 - 500 000 Ar: 1200 Ar</li>
                                <li>500 001 - 1 000 000 Ar: 2500 Ar</li>
                                <li>> 1 000 000 Ar: 5000 Ar</li>
                            </ul>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
