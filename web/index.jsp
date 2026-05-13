<%-- 
    Document   : index
    Created on : May 8, 2026, 5:29:59 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/shared/header.jsp">
    <jsp:param name="page" value="dashboard"/>
</jsp:include>

<div class="content-wrapper">
    <div class="alert alert-info alert-dismissible fade show mb-4" role="alert">
        <i class="fas fa-welcome"></i> Bienvenue sur la plateforme de gestion Mobile Money!
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
    
    <div class="row">
        <div class="col-md-6 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-header card-header-custom">
                    <i class="fas fa-chart-line"></i> Statistiques
                </div>
                <div class="card-body">
                    <p>Consultez les statistiques de votre plateforme dans le tableau de bord.</p>
                    <a href="${pageContext.request.contextPath}/" class="btn btn-primary-custom">
                        Voir le tableau de bord
                    </a>
                </div>
            </div>
        </div>
        
        <div class="col-md-6 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-header card-header-custom">
                    <i class="fas fa-rocket"></i> Actions
                </div>
                <div class="card-body">
                    <div class="list-group">
                        <a href="${pageContext.request.contextPath}/envoi?action=showForm" class="list-group-item list-group-item-action">
                            <i class="fas fa-paper-plane text-primary"></i> Effectuer un envoi
                        </a>
                        <a href="${pageContext.request.contextPath}/client?action=showForm" class="list-group-item list-group-item-action">
                            <i class="fas fa-user-plus text-success"></i> Ajouter un client
                        </a>
                        <a href="${pageContext.request.contextPath}/search" class="list-group-item list-group-item-action">
                            <i class="fas fa-search text-info"></i> Rechercher un client
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
