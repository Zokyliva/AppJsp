<%-- 
    Document   : error
    Created on : May 8, 2026, 6:07:44 AM
    Author     : Zoky_liva
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" isErrorPage="true" pageEncoding="UTF-8"%>
<jsp:include page="shared/header.jsp"/>

<div class="content-wrapper">
    <div class="row justify-content-center">
        <div class="col-md-8 text-center">
            <div class="card shadow-sm">
                <div class="card-body p-5">
                    <i class="fas fa-exclamation-triangle" style="font-size: 80px; color: #dc3545;"></i>
                    <h1 class="mt-3">Une erreur est survenue</h1>
                    <p class="text-muted">
                        <% if(request.getParameter("msg") != null) { %>
                            <%= request.getParameter("msg") %>
                        <% } else if(exception != null) { %>
                            <%= exception.getMessage() %>
                        <% } else { %>
                            Veuillez réessayer plus tard ou contacter l'administrateur.
                        <% } %>
                    </p>
                    <a href="${pageContext.request.contextPath}/" class="btn btn-primary-custom">
                        <i class="fas fa-home"></i> Retour à l'accueil
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="shared/footer.jsp"/>
