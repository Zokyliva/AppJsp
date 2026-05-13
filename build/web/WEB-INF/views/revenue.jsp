<%-- 
    Document   : revenue
    Created on : May 8, 2026, 6:07:34 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<%
    Map<String, Object> revenue = (Map<String, Object>) request.getAttribute("revenue");
    String periode = (String) request.getAttribute("periode");
    String startDate = (String) request.getAttribute("startDate");
    String endDate = (String) request.getAttribute("endDate");
    
    int fraisEnvoi = 0;
    int fraisRetrait = 0;
    int total = 0;
    int nbEnvois = 0;
    int nbRetraits = 0;
    
    if (revenue != null) {
        fraisEnvoi = (int) revenue.getOrDefault("fraisEnvoi", 0);
        fraisRetrait = (int) revenue.getOrDefault("fraisRetrait", 0);
        total = (int) revenue.getOrDefault("total", 0);
        nbEnvois = (int) revenue.getOrDefault("nbEnvois", 0);
        nbRetraits = (int) revenue.getOrDefault("nbRetraits", 0);
    }
    
    double pourcentageEnvoi = total > 0 ? (fraisEnvoi * 100.0 / total) : 0;
    double pourcentageRetrait = total > 0 ? (fraisRetrait * 100.0 / total) : 0;
%>
<jsp:include page="shared/header.jsp">
    <jsp:param name="page" value="revenue"/>
</jsp:include>

<div class="content-wrapper">
    <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap">
        <div>
            <h1 class="mb-0">
                <i class="fas fa-chart-line" style="color: #ffd54f;"></i> 
                Recette totale de l'opérateur
            </h1>
            <p class="text-muted mt-2">
                <i class="fas fa-info-circle"></i> <%= periode %>
            </p>
        </div>
        <button class="btn btn-primary-custom" onclick="window.location.href='${pageContext.request.contextPath}/revenue'">
            <i class="fas fa-sync-alt"></i> Toutes périodes
        </button>
    </div>
    
    <!-- Filtre par période -->
    <div class="card shadow-sm mb-4 border-0">
        <div class="card-header card-header-custom">
            <h5 class="mb-0"><i class="fas fa-filter"></i> Filtrer par période</h5>
        </div>
        <div class="card-body">
            <form method="GET" action="${pageContext.request.contextPath}/revenue" class="row g-3">
                <div class="col-md-5">
                    <label class="form-label fw-bold">Date début</label>
                    <input type="date" class="form-control" name="startDate" 
                           value="<%= startDate != null ? startDate : "" %>" required>
                </div>
                <div class="col-md-5">
                    <label class="form-label fw-bold">Date fin</label>
                    <input type="date" class="form-control" name="endDate" 
                           value="<%= endDate != null ? endDate : "" %>" required>
                </div>
                <div class="col-md-2 d-flex align-items-end">
                    <button type="submit" class="btn btn-primary-custom w-100">
                        <i class="fas fa-search"></i> Filtrer
                    </button>
                </div>
            </form>
        </div>
    </div>
    
    <!-- Cartes statistiques -->
    <div class="row mb-4">
        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card stat-card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="text-muted mb-1">Total Transactions</h6>
                            <h2 class="mb-0"><%= nbEnvois + nbRetraits %></h2>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-exchange-alt fa-2x" style="color: #1a237e;"></i>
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
                            <h6 class="text-muted mb-1">Envois</h6>
                            <h2 class="mb-0"><%= nbEnvois %></h2>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-paper-plane fa-2x" style="color: #1a237e;"></i>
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
                            <h6 class="text-muted mb-1">Retraits</h6>
                            <h2 class="mb-0"><%= nbRetraits %></h2>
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
                            <h6 class="text-muted mb-1">Recette Totale</h6>
                            <h2 class="mb-0" style="color: #ffd54f;"><%= String.format("%,d", total) %> Ar</h2>
                        </div>
                        <div class="rounded-circle p-3" style="background-color: #fff9c4;">
                            <i class="fas fa-chart-line fa-2x" style="color: #1a237e;"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Détail des revenus -->
    <div class="row">
        <div class="col-md-6 mb-4">
            <div class="card shadow-sm border-0 h-100">
                <div class="card-header" style="background-color: #1a237e; color: white;">
                    <h5 class="mb-0"><i class="fas fa-percent"></i> Détail des frais</h5>
                </div>
                <div class="card-body">
                    <table class="table table-borderless">
                        <tr>
                            <td><i class="fas fa-paper-plane text-primary"></i> Frais d'envoi</td>
                            <td class="fw-bold text-end"><%= String.format("%,d", fraisEnvoi) %> Ar</td>
                            <td class="text-end"><span class="badge bg-primary"><%= String.format("%.1f", pourcentageEnvoi) %>%</span></td>
                        </tr>
                        <tr>
                            <td><i class="fas fa-money-bill-wave text-warning"></i> Frais de retrait</td>
                            <td class="fw-bold text-end"><%= String.format("%,d", fraisRetrait) %> Ar</td>
                            <td class="text-end"><span class="badge bg-warning text-dark"><%= String.format("%.1f", pourcentageRetrait) %>%</span></td>
                        </tr>
                        <tr class="border-top">
                            <td class="fw-bold"><i class="fas fa-chart-line"></i> TOTAL</td>
                            <td class="fw-bold text-end fs-4" style="color: #ffd54f;"><%= String.format("%,d", total) %> Ar</td>
                            <td class="text-end"><span class="badge bg-success">100%</span></td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>
        
        <div class="col-md-6 mb-4">
            <div class="card shadow-sm border-0 h-100">
                <div class="card-header" style="background-color: #1a237e; color: white;">
                    <h5 class="mb-0"><i class="fas fa-chart-pie"></i> Répartition</h5>
                </div>
                <div class="card-body">
                    <div class="progress mb-3" style="height: 35px;">
                        <div class="progress-bar bg-primary" 
                             style="width: <%= pourcentageEnvoi %>%">
                            Frais envoi: <%= String.format("%,d", fraisEnvoi) %> Ar
                        </div>
                        <div class="progress-bar bg-warning text-dark" 
                             style="width: <%= pourcentageRetrait %>%">
                            Frais retrait: <%= String.format("%,d", fraisRetrait) %> Ar
                        </div>
                    </div>
                    
                    <!-- Graphique simple en barres -->
                    <div class="mt-4">
                        <h6 class="text-muted">Comparaison mensuelle (simulée)</h6>
                        <canvas id="revenueChart" width="400" height="200" style="max-width: 100%;"></canvas>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Information supplémentaire -->
    <div class="alert alert-info mt-3">
        <i class="fas fa-info-circle"></i> 
        <strong>Information:</strong> La recette totale correspond à la somme de tous les frais d'envoi et de retrait perçus par l'opérateur.
    </div>
</div>

<!-- Chart.js pour le graphique -->
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script>
    var ctx = document.getElementById('revenueChart').getContext('2d');
    var chart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Frais d\'envoi', 'Frais de retrait'],
            datasets: [{
                label: 'Montant (Ar)',
                data: [<%= fraisEnvoi %>, <%= fraisRetrait %>],
                backgroundColor: ['#1a237e', '#ffd54f'],
                borderColor: ['#0d1b5e', '#e6c300'],
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            scales: {
                y: {
                    beginAtZero: true,
                    ticks: {
                        callback: function(value) {
                            return value.toLocaleString() + ' Ar';
                        }
                    }
                }
            },
            plugins: {
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            return context.dataset.label + ': ' + context.raw.toLocaleString() + ' Ar';
                        }
                    }
                }
            }
        }
    });
</script>

<jsp:include page="shared/footer.jsp"/>
