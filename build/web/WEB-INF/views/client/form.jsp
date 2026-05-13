<%-- 
    Document   : form
    Created on : May 8, 2026, 6:01:09 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="src.model.Client" %>
<%
    Client client = (Client) request.getAttribute("client");
    boolean isEdit = (client != null);
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="clients"/>
</jsp:include>

<div class="content-wrapper">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-header card-header-custom">
                    <h4 class="mb-0">
                        <i class="fas fa-user"></i> 
                        <%= isEdit ? "Modifier le client" : "Ajouter un nouveau client" %>
                    </h4>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/client" method="POST">
                        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
                        
                        <% if(isEdit) { %>
                            <input type="hidden" name="numtel" value="<%= client.getNumtel() %>">
                        <% } %>
                        
                        <div class="mb-3">
                            <label for="numtel" class="form-label">Numéro de téléphone *</label>
                            <input type="tel" class="form-control" id="numtel" name="numtel" 
                                   value="<%= isEdit ? client.getNumtel() : "" %>"
                                   pattern="03[0-9]{8}" 
                                   title="Format: 03XXXXXXXX (10 chiffres)"
                                   <%= isEdit ? "readonly" : "required" %>>
                            <small class="text-muted">Format: 03XXXXXXXX (ex: 0341234567)</small>
                        </div>
                        
                        <div class="mb-3">
                            <label for="nom" class="form-label">Nom complet *</label>
                            <input type="text" class="form-control" id="nom" name="nom" 
                                   value="<%= isEdit ? client.getNom() : "" %>" required>
                        </div>
                        
                        <div class="mb-3">
                            <label class="form-label">Sexe *</label>
                            <div class="form-check">
                                <input class="form-check-input" type="radio" name="sexe" id="sexeM" value="M" 
                                       <%= (isEdit && "M".equals(client.getSexe())) ? "checked" : "" %> required>
                                <label class="form-check-label" for="sexeM">
                                    <i class="fas fa-mars"></i> Masculin
                                </label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="radio" name="sexe" id="sexeF" value="F"
                                       <%= (isEdit && "F".equals(client.getSexe())) ? "checked" : "" %>>
                                <label class="form-check-label" for="sexeF">
                                    <i class="fas fa-venus"></i> Féminin
                                </label>
                            </div>
                        </div>
                        
                        <div class="mb-3">
                            <label for="age" class="form-label">Âge *</label>
                            <input type="number" class="form-control" id="age" name="age" 
                                   value="<%= isEdit ? client.getAge() : "" %>" 
                                   min="0" max="150" required>
                        </div>
                        
                        <div class="mb-3">
                            <label for="solde" class="form-label">Solde initial (Ar) *</label>
                            <input type="number" class="form-control" id="solde" name="solde" 
                                   value="<%= isEdit ? client.getSolde() : "0" %>" 
                                   min="0" step="100" required>
                        </div>
                        
                        <div class="mb-3">
                            <label for="mail" class="form-label">Adresse email *</label>
                            <input type="email" class="form-control" id="mail" name="mail" 
                                   value="<%= isEdit ? client.getMail() : "" %>" required>
                            <small class="text-muted">Exemple: nom@domaine.com</small>
                        </div>
                        
                        <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                            <button type="submit" class="btn btn-primary-custom">
                                <i class="fas fa-save"></i> Enregistrer
                            </button>
                            <a href="${pageContext.request.contextPath}/client" class="btn btn-secondary">
                                <i class="fas fa-times"></i> Annuler
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views//shared/footer.jsp"/>
