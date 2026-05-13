<%-- 
    Document   : form
    Created on : May 8, 2026, 6:02:04 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="src.model.FraisEnvoi" %>
<%
    FraisEnvoi frais = (FraisEnvoi) request.getAttribute("frais");
    boolean isEdit = (frais != null);
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="frais"/>
</jsp:include>

<div class="content-wrapper">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-header card-header-custom">
                    <h4 class="mb-0">
                        <i class="fas fa-percent"></i> 
                        <%= isEdit ? "Modifier" : "Ajouter" %> un barème de frais d'envoi
                    </h4>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/fraisEnvoi" method="POST">
                        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
                        
                        <div class="mb-3">
                            <label for="idEnv" class="form-label">Identifiant *</label>
                            <input type="text" class="form-control" id="idEnv" name="idEnv" 
                                   value="<%= isEdit ? frais.getIdEnv() : "" %>"
                                   <%= isEdit ? "readonly" : "required" %>>
                            <small class="text-muted">Ex: E001, E002, ...</small>
                        </div>
                        
                        <div class="mb-3">
                            <label for="montant1" class="form-label">Montant minimum (Ar) *</label>
                            <input type="number" class="form-control" id="montant1" name="montant1" 
                                   value="<%= isEdit ? frais.getMontant1() : "" %>" required>
                        </div>
                        
                        <div class="mb-3">
                            <label for="montant2" class="form-label">Montant maximum (Ar) *</label>
                            <input type="number" class="form-control" id="montant2" name="montant2" 
                                   value="<%= isEdit ? frais.getMontant2() : "" %>" required>
                        </div>
                        
                        <div class="mb-3">
                            <label for="fraisEnv" class="form-label">Frais d'envoi (Ar) *</label>
                            <input type="number" class="form-control" id="fraisEnv" name="fraisEnv" 
                                   value="<%= isEdit ? frais.getFraisEnv() : "" %>" required>
                        </div>
                        
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary-custom">
                                <i class="fas fa-save"></i> Enregistrer
                            </button>
                            <a href="${pageContext.request.contextPath}/fraisEnvoi?action=list" class="btn btn-secondary">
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
