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
public class Retrait {
    private String idRet;
    private String numtel;
    private int montant;
    private Date dateRetrait;
    private String idEnv;
    private int fraisRetraitPaye;
    
    // Constructeurs
    public Retrait() {}
    
    // Getters et Setters
    public String getIdRet() { return idRet; }
    public void setIdRet(String idRet) { this.idRet = idRet; }
    
    public String getNumtel() { return numtel; }
    public void setNumtel(String numtel) { this.numtel = numtel; }
    
    public int getMontant() { return montant; }
    public void setMontant(int montant) { this.montant = montant; }
    
    public Date getDateRetrait() { return dateRetrait; }
    public void setDateRetrait(Date dateRetrait) { this.dateRetrait = dateRetrait; }
    
    public String getIdEnv() { return idEnv; }
    public void setIdEnv(String idEnv) { this.idEnv = idEnv; }
    
    public int getFraisRetraitPaye() { return fraisRetraitPaye; }
    public void setFraisRetraitPaye(int fraisRetraitPaye) { this.fraisRetraitPaye = fraisRetraitPaye; }
}
