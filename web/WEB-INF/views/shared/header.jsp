<%-- 
    Document   : header
    Created on : May 8, 2026, 6:04:54 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mobile Money - Gestion de transactions</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    
    <style>
        :root {
            --primary-blue: #1a237e;
            --primary-yellow: #ffd54f;
            --danger-red: #dc3545;
            --light-bg: #fff9c4;
        }
        
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }
        
        .navbar-custom {
            background-color: var(--primary-blue) !important;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        
        .navbar-custom .navbar-brand,
        .navbar-custom .nav-link {
            color: white !important;
        }
        
        .navbar-custom .nav-link:hover {
            color: var(--primary-yellow) !important;
        }
        
        .sidebar {
            background-color: white;
            box-shadow: 2px 0 5px rgba(0,0,0,0.1);
            min-height: calc(100vh - 56px);
        }
        
        .sidebar .nav-link {
            color: var(--primary-blue);
            padding: 12px 20px;
            border-radius: 8px;
            margin: 4px 0;
            transition: all 0.3s;
        }
        
        .sidebar .nav-link:hover {
            background-color: var(--light-bg);
            color: var(--primary-blue);
        }
        
        .sidebar .nav-link.active {
            background-color: var(--primary-yellow);
            color: var(--primary-blue);
            font-weight: bold;
        }
        
        .sidebar .nav-link i {
            margin-right: 10px;
            width: 20px;
        }
        
        .btn-primary-custom {
            background-color: var(--primary-blue);
            border-color: var(--primary-blue);
            color: white;
        }
        
        .btn-primary-custom:hover {
            background-color: #0d1b5e;
            border-color: #0d1b5e;
            color: white;
        }
        
        .btn-danger-custom {
            background-color: var(--danger-red);
            border-color: var(--danger-red);
        }
        
        .card-header-custom {
            background-color: var(--primary-yellow);
            color: var(--primary-blue);
            font-weight: bold;
        }
        
        .table-header-custom {
            background-color: var(--primary-blue);
            color: white;
        }
        
        .footer-custom {
            background-color: var(--primary-blue);
            color: white;
            padding: 15px 0;
            margin-top: auto;
        }
        
        .content-wrapper {
            padding: 20px;
        }
        
        .stat-card {
            border-left: 4px solid var(--primary-yellow);
            transition: transform 0.3s;
        }
        
        .stat-card:hover {
            transform: translateY(-5px);
        }
        
        .main-content {
            padding: 20px;
        }
        
        @media (max-width: 768px) {
            .sidebar {
                min-height: auto;
                margin-bottom: 20px;
            }
        }
    </style>
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-custom">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <i class="fas fa-money-bill-wave"></i> Mobile Money
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/">
                            <i class="fas fa-home"></i> Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/client">
                            <i class="fas fa-users"></i> Clients
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/envoi?action=showForm">
                            <i class="fas fa-paper-plane"></i> Envoyer
                        </a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    
    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-md-2 col-lg-2 d-md-block sidebar collapse show p-0">
                <div class="pt-3">
                    <ul class="nav flex-column">
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'dashboard' ? 'active' : ''}" href="${pageContext.request.contextPath}/">
                                <i class="fas fa-tachometer-alt"></i> Dashboard
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'clients' ? 'active' : ''}" href="${pageContext.request.contextPath}/client">
                                <i class="fas fa-user-friends"></i> Clients
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'envois' ? 'active' : ''}" href="${pageContext.request.contextPath}/envoi?action=list">
                                <i class="fas fa-exchange-alt"></i> Envois
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'retraits' ? 'active' : ''}" href="${pageContext.request.contextPath}/retrait?action=list">
                                <i class="fas fa-money-bill-wave"></i> Retraits
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/search">
                                <i class="fas fa-search"></i> Rechercher Client
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/searchOperation">
                                <i class="fas fa-calendar-alt"></i> Recherche par Date
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'revenue' ? 'active' : ''}" href="${pageContext.request.contextPath}/revenue">
                                <i class="fas fa-chart-line"></i> Recette Totale
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'fraisEnvoi' ? 'active' : ''}" href="${pageContext.request.contextPath}/fraisEnvoi?action=list">
                                <i class="fas fa-percent"></i> Frais d'Envoi
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${param.page == 'fraisRecep' ? 'active' : ''}" href="${pageContext.request.contextPath}/fraisRecep?action=list">
                                <i class="fas fa-percent"></i> Frais de Réception
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
            
            <!-- Main Content -->
            <main class="col-md-10 col-lg-10 ms-sm-auto px-0">
                <div class="main-content">
