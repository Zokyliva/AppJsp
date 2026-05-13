/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.model;


import java.util.Date;
/**
 *
 * @author Zoky_liva
 */
public class Envoi {
    private String idEnv;
    private String numEnvoyeur;
    private String numRecepteur;
    private int montant;
    private Date dateEnvoi;
    private boolean payerFraisRetrait;
    private String raison;
    private int fraisEnvApplied;
    private int fraisRetraitApplied;
    
    // Constructeurs
    public Envoi() {}
    
    // Getters et Setters
    public String getIdEnv() { return idEnv; }
    public void setIdEnv(String idEnv) { this.idEnv = idEnv; }
    
    public String getNumEnvoyeur() { return numEnvoyeur; }
    public void setNumEnvoyeur(String numEnvoyeur) { this.numEnvoyeur = numEnvoyeur; }
    
    public String getNumRecepteur() { return numRecepteur; }
    public void setNumRecepteur(String numRecepteur) { this.numRecepteur = numRecepteur; }
    
    public int getMontant() { return montant; }
    public void setMontant(int montant) { this.montant = montant; }
    
    public Date getDateEnvoi() { return dateEnvoi; }
    public void setDateEnvoi(Date dateEnvoi) { this.dateEnvoi = dateEnvoi; }
    
    public boolean isPayerFraisRetrait() { return payerFraisRetrait; }
    public void setPayerFraisRetrait(boolean payerFraisRetrait) { this.payerFraisRetrait = payerFraisRetrait; }
    
    public String getRaison() { return raison; }
    public void setRaison(String raison) { this.raison = raison; }
    
    public int getFraisEnvApplied() { return fraisEnvApplied; }
    public void setFraisEnvApplied(int fraisEnvApplied) { this.fraisEnvApplied = fraisEnvApplied; }
    
    public int getFraisRetraitApplied() { return fraisRetraitApplied; }
    public void setFraisRetraitApplied(int fraisRetraitApplied) { this.fraisRetraitApplied = fraisRetraitApplied; }
    
    public int getTotalFrais() {
        return fraisEnvApplied + (payerFraisRetrait ? fraisRetraitApplied : 0);
    }
}
