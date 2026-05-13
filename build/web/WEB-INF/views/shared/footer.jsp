<%-- 
    Document   : footer
    Created on : May 8, 2026, 6:05:07 AM
    Author     : Zoky_liva
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
                </div> <!-- fermeture de main-content -->
            </main>
        </div> <!-- fermeture de row -->
    </div> <!-- fermeture de container-fluid -->
    
    <footer class="footer-custom text-center">
        <div class="container">
            <p class="mb-0">&copy; 2026 Mobile Money - Tous droits réservés</p>
            <small>Système de transfert d'argent sécurisé</small>
        </div>
    </footer>
    
    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Auto-hide alerts after 5 seconds
        setTimeout(function() {
            var alerts = document.querySelectorAll('.alert');
            alerts.forEach(function(alert) {
                var bsAlert = new bootstrap.Alert(alert);
                bsAlert.close();
            });
        }, 5000);
        
        // Confirmation before delete
        function confirmDelete(message) {
            return confirm(message || 'Êtes-vous sûr de vouloir supprimer cet élément ?');
        }
    </script>
</body>
</html>
