<%-- 
    Document   : list
    Created on : May 8, 2026, 6:02:28 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, src.model.FraisRecep" %>
<%
    List<FraisRecep> fraisList = (List<FraisRecep>) request.getAttribute("fraisList");
    
    // Calculer quelques statistiques
    int totalFrais = 0;
    int totalTranches = 0;
    String minTranche = "";
    String maxTranche = "";
    
    if (fraisList != null && !fraisList.isEmpty()) {
        totalTranches = fraisList.size();
        for (FraisRecep f : fraisList) {
            totalFrais += f.getFraisRec();
        }
        minTranche = fraisList.get(0).getTranche();
        maxTranche = fraisList.get(fraisList.size() - 1).getTranche();
    }
%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="frais"/>
</jsp:include>

<div class="content-wrapper">
    <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap">
        <div>
            <h1 class="mb-0">
                <i class="fas fa-percent" style="color: #ffd54f;"></i> 
                Gestion des Frais de Réception
            </h1>
            <p class="text-muted mt-2">
                <i class="fas fa-info-circle"></i> Gérez les barèmes des frais applicables lors des retraits d'argent
            </p>
        </div>
        <a href="${pageContext.request.contextPath}/fraisRecep?action=showForm" class="btn btn-primary-custom btn-lg mt-2 mt-sm-0">
            <i class="fas fa-plus-circle"></i> Nouveau Barème
        </a>
    </div>
    
    <!-- Cartes statistiques -->
    <div class="row mb-4">
        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card stat-card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted mb-1">Total Barèmes</h6>
                            <h2 class="mb-0"><%= totalTranches %></h2>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-chart-line fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card stat-card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted mb-1">Total Frais</h6>
                            <h2 class="mb-0"><%= String.format("%,d", totalFrais) %> Ar</h2>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-money-bill-wave fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card stat-card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted mb-1">Tranche Min</h6>
                            <h6 class="mb-0 text-truncate"><%= minTranche %></h6>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-arrow-down fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card stat-card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted mb-1">Tranche Max</h6>
                            <h6 class="mb-0 text-truncate"><%= maxTranche %></h6>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-arrow-up fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <div class="card shadow-sm border-0">
        <div class="card-header card-header-custom">
            <div class="d-flex justify-content-between align-items-center">
                <h5 class="mb-0">
                    <i class="fas fa-list"></i> Liste des barèmes
                </h5>
                <div class="input-group w-auto">
                    <span class="input-group-text bg-white">
                        <i class="fas fa-search text-muted"></i>
                    </span>
                    <input type="text" id="searchInput" class="form-control" placeholder="Rechercher..." style="max-width: 200px;">
                </div>
            </div>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover" id="fraisTable">
                    <thead class="table-header-custom">
                        <tr>
                            <th style="width: 20%">ID</th>
                            <th style="width: 40%">Tranche (Ar)</th>
                            <th style="width: 25%">Frais de réception (Ar)</th>
                            <th style="width: 15%">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if(fraisList != null && !fraisList.isEmpty()) { 
                            for(FraisRecep f : fraisList) { %>
                                <tr class="align-middle">
                                    <td>
                                        <span class="badge bg-primary bg-opacity-25 text-primary px-3 py-2">
                                            <i class="fas fa-tag me-1"></i> <%= f.getIdRec() %>
                                        </span>
                                    </td>
                                    <td>
                                        <strong><%= f.getTranche() %></strong>
                                        <div class="progress mt-1" style="height: 4px;">
                                            <div class="progress-bar bg-warning" style="width: 75%"></div>
                                        </div>
                                    </td>
                                    <td>
                                        <span class="fw-bold text-success">
                                            <i class="fas fa-arrow-right"></i> <%= String.format("%,d", f.getFraisRec()) %> Ar
                                        </span>
                                    </td>
                                    <td>
                                        <div class="btn-group" role="group">
                                            <a href="${pageContext.request.contextPath}/fraisRecep?action=edit&idRec=<%= f.getIdRec() %>" 
                                               class="btn btn-sm btn-warning me-1" 
                                               data-bs-toggle="tooltip" 
                                               title="Modifier">
                                                <i class="fas fa-edit"></i>
                                            </a>
                                            <a href="${pageContext.request.contextPath}/fraisRecep?action=delete&idRec=<%= f.getIdRec() %>" 
                                               class="btn btn-sm btn-danger-custom"
                                               onclick="return confirm('⚠️ Êtes-vous sûr de vouloir supprimer ce barème ?')"
                                               data-bs-toggle="tooltip" 
                                               title="Supprimer">
                                                <i class="fas fa-trash-alt"></i>
                                            </a>
                                        </div>
                                    </td>
                                </tr>
                        <%  } 
                        } else { %>
                            <tr>
                                <td colspan="4" class="text-center py-5">
                                    <i class="fas fa-inbox fa-3x text-muted mb-3 d-block"></i>
                                    <h5 class="text-muted">Aucun barème de frais trouvé</h5>
                                    <p class="text-muted small">Cliquez sur "Nouveau Barème" pour ajouter votre premier barème</p>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
        <div class="card-footer bg-white">
            <div class="d-flex justify-content-between align-items-center">
                <small class="text-muted">
                    <i class="fas fa-database"></i> Total: <%= totalTranches %> barème(s)
                </small>
                <small class="text-muted">
                    <i class="fas fa-clock"></i> Dernière mise à jour: <%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date()) %>
                </small>
            </div>
        </div>
    </div>
</div>

<!-- Script pour la recherche dynamique -->
<script>
    document.addEventListener('DOMContentLoaded', function() {
        // Activer les tooltips
        var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
        var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
            return new bootstrap.Tooltip(tooltipTriggerEl);
        });
        
        // Recherche dynamique
        var searchInput = document.getElementById('searchInput');
        if (searchInput) {
            searchInput.addEventListener('keyup', function() {
                var searchText = this.value.toLowerCase();
                var table = document.getElementById('fraisTable');
                var rows = table.getElementsByTagName('tbody')[0].getElementsByTagName('tr');
                
                for (var i = 0; i < rows.length; i++) {
                    var row = rows[i];
                    var text = row.textContent.toLowerCase();
                    if (text.indexOf(searchText) > -1) {
                        row.style.display = '';
                    } else {
                        row.style.display = 'none';
                    }
                }
            });
        }
    });
</script>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>


