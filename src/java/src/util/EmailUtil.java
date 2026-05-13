/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailUtil {
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587";
    private static final String EMAIL_FROM = "heriniainao807@gmail.com";
    // ⚠️ REMPLACEZ PAR LE NOUVEAU MOT DE PASSE GÉNÉRÉ (sans espaces)
    private static final String EMAIL_PASSWORD = "owpfmoynprnbjhcq"; // ← METTEZ VOTRE NOUVEAU MDP ICI
    
    public static void sendTransactionNotification(String toEmail, String nomClient, String type, String montant, String details) {
        if (toEmail == null || toEmail.trim().isEmpty()) {
            System.err.println("❌ Email invalide pour " + nomClient);
            return;
        }
        
        String subject = "📱 Notification de transaction - Mobile Money";
        String body = String.format(
            "Bonjour %s,\n\n" +
            "Nous vous informons d'une transaction sur votre compte Mobile Money :\n\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
            "📊 Type : %s\n" +
            "💰 Montant : %s Ar\n" +
            "📝 Détails : %s\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n" +
            "✅ Transaction effectuée avec succès.\n\n" +
            "Cordialement,\n" +
            "🏦 L'équipe Mobile Money",
            nomClient, type, montant, details
        );
        
        sendEmail(toEmail, subject, body);
    }
    
    public static void sendWelcomeEmail(String toEmail, String nomClient) {
        String subject = "🎉 Bienvenue sur Mobile Money";
        String body = String.format(
            "Bonjour %s,\n\n" +
            "Bienvenue sur notre service Mobile Money !\n\n" +
            "✨ Vous pouvez désormais effectuer des transferts d'argent.\n\n" +
            "Cordialement,\n" +
            "🏦 L'équipe Mobile Money",
            nomClient
        );
        
        sendEmail(toEmail, subject, body);
    }
    
    public static void sendEnvoiNotification(String envoyeurEmail, String envoyeurNom, 
                                              String recepteurEmail, String recepteurNom,
                                              int montant, int frais) {
        // Notification envoyeur
        String subjectEnvoyeur = "📤 Confirmation d'envoi - Mobile Money";
        String bodyEnvoyeur = String.format(
            "Bonjour %s,\n\n" +
            "✅ Votre transfert a été effectué avec succès !\n\n" +
            "💸 Montant envoyé : %d Ar\n" +
            "💰 Frais : %d Ar\n" +
            "👤 Destinataire : %s\n\n" +
            "Cordialement,\n" +
            "L'équipe Mobile Money",
            envoyeurNom, montant, frais, recepteurNom
        );
        sendEmail(envoyeurEmail, subjectEnvoyeur, bodyEnvoyeur);
        
        // Notification récepteur
        String subjectRecepteur = "📥 Réception d'argent - Mobile Money";
        String bodyRecepteur = String.format(
            "Bonjour %s,\n\n" +
            "✅ Vous avez reçu un virement !\n\n" +
            "💰 Montant reçu : %d Ar\n" +
            "👤 Expéditeur : %s\n\n" +
            "Cordialement,\n" +
            "L'équipe Mobile Money",
            recepteurNom, montant, envoyeurNom
        );
        sendEmail(recepteurEmail, subjectRecepteur, bodyRecepteur);
    }
    
    private static void sendEmail(String toEmail, String subject, String body) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);
        props.put("mail.smtp.ssl.trust", SMTP_HOST);
        
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL_FROM, EMAIL_PASSWORD);
            }
        });
        
        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(EMAIL_FROM));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);
            System.out.println("✅ Email envoyé avec succès à: " + toEmail);
        } catch (MessagingException e) {
            System.err.println("❌ ERREUR envoi email à " + toEmail + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}

