<%-- 
    Document   : dashboard
    Created on : May 8, 2026, 6:06:25 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.dao.*, src.model.*" %>
<%
    ClientDAO clientDAO = new ClientDAO();
    EnvoiDAO envoiDAO = new EnvoiDAO();
    RevenueDAO revenueDAO = new RevenueDAO();
    
    List<Client> clients = clientDAO.findAll();
    List<Envoi> envois = envoiDAO.findAll();
    Map<String, Integer> revenue = revenueDAO.getTotalRevenue();
    
    int totalClients = clients != null ? clients.size() : 0;
    int totalEnvois = envois != null ? envois.size() : 0;
    int totalRevenue = revenue != null ? revenue.get("total") : 0;
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="dashboard"/>
</jsp:include>

<div class="content-wrapper">
    <h1 class="mb-4">Tableau de bord</h1>
    
    <div class="alert alert-info alert-dismissible fade show mb-4" role="alert">
        <i class="fas fa-info-circle"></i> Bienvenue sur la plateforme de gestion Mobile Money!
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
    
    <!-- Statistiques Cards -->
    <div class="row mb-4">
        <div class="col-md-4 mb-3">
            <div class="card stat-card shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted">Total Clients</h6>
                            <h2 class="mb-0"><%= totalClients %></h2>
                        </div>
                        <div class="bg-warning rounded-circle p-3">
                            <i class="fas fa-users fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="col-md-4 mb-3">
            <div class="card stat-card shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted">Transactions</h6>
                            <h2 class="mb-0"><%= totalEnvois %></h2>
                        </div>
                        <div class="bg-warning rounded-circle p-3">
                            <i class="fas fa-exchange-alt fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="col-md-4 mb-3">
            <div class="card stat-card shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted">Chiffre d'affaires</h6>
                            <h2 class="mb-0"><%= String.format("%,d", totalRevenue) %> Ar</h2>
                        </div>
                        <div class="bg-warning rounded-circle p-3">
                            <i class="fas fa-chart-line fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Actions Rapides -->
    <div class="row">
        <div class="col-md-6 mb-4">
            <div class="card shadow-sm">
                <div class="card-header card-header-custom">
                    <i class="fas fa-bolt"></i> Actions Rapides
                </div>
                <div class="card-body">
                    <div class="d-grid gap-2">
                        <a href="${pageContext.request.contextPath}/envoi?action=showForm" 
                           class="btn btn-primary-custom">
                            <i class="fas fa-paper-plane"></i> Effectuer un Envoi
                        </a>
                        <a href="${pageContext.request.contextPath}/client?action=showForm" 
                           class="btn btn-outline-primary">
                            <i class="fas fa-user-plus"></i> Nouveau Client
                        </a>
                        <a href="${pageContext.request.contextPath}/search" 
                           class="btn btn-outline-primary">
                            <i class="fas fa-search"></i> Rechercher un Client
                        </a>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="col-md-6 mb-4">
            <div class="card shadow-sm">
                <div class="card-header card-header-custom">
                    <i class="fas fa-info-circle"></i> Informations
                </div>
                <div class="card-body">
                    <p><i class="fas fa-check-circle text-success"></i> Système de transfert d'argent sécurisé</p>
                    <p><i class="fas fa-envelope text-info"></i> Notifications par email automatiques</p>
                    <p><i class="fas fa-file-pdf text-danger"></i> Génération de relevés PDF</p>
                    <p><i class="fas fa-chart-bar text-warning"></i> Suivi des revenus en temps réel</p>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>