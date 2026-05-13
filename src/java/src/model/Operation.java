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
public class Operation {
    private Date date;
    private String type; // "ENVOI" ou "RETRAIT"
    private String idTransaction;
    private String numSource; // Envoyeur pour envoi, Client pour retrait
    private String numDestination; // Récepteur pour envoi, null pour retrait
    private int montant;
    private int frais;
    private String raison;
    private int debit;
    private int credit;
    
    // Constructeur pour ENVOI
    public Operation(Envoi envoi) {
        this.date = envoi.getDateEnvoi();
        this.type = "ENVOI";
        this.idTransaction = envoi.getIdEnv();
        this.numSource = envoi.getNumEnvoyeur();
        this.numDestination = envoi.getNumRecepteur();
        this.montant = envoi.getMontant();
        this.frais = envoi.getTotalFrais();
        this.raison = envoi.getRaison();
    }
    
    // Constructeur pour RETRAIT
    public Operation(Retrait retrait) {
        this.date = retrait.getDateRetrait();
        this.type = "RETRAIT";
        this.idTransaction = retrait.getIdRet();
        this.numSource = retrait.getNumtel();
        this.numDestination = null;
        this.montant = retrait.getMontant();
        this.frais = retrait.getFraisRetraitPaye();
        this.raison = "Retrait d'argent";
    }
    
    // Getters
    public Date getDate() { return date; }
    public String getType() { return type; }
    public String getIdTransaction() { return idTransaction; }
    public String getNumSource() { return numSource; }
    public String getNumDestination() { return numDestination; }
    public int getMontant() { return montant; }
    public int getFrais() { return frais; }
    public String getRaison() { return raison; }
    
    public String getMontantFormate() {
        return String.format("%,d", montant) + " Ar";
    }
    
    public String getFraisFormate() {
        return String.format("%,d", frais) + " Ar";
    }
    
    public String getTypeBadge() {
        if ("ENVOI".equals(type)) {
            return "<span class='badge bg-primary'><i class='fas fa-paper-plane'></i> Envoi</span>";
        } else {
            return "<span class='badge bg-warning text-dark'><i class='fas fa-money-bill-wave'></i> Retrait</span>";
        }
    }
    
    public Operation() {}
    
    public Operation(Date date, String raison, int debit, int credit, String type) {
        this.date = date;
        this.raison = raison;
        this.debit = debit;
        this.credit = credit;
        this.type = type;
    }
    
    // Getters et Setters 
    public int getDebit() { return debit; }
    public void setDebit(int debit) { this.debit = debit; }
    
    public int getCredit() { return credit; }
    public void setCredit(int credit) { this.credit = credit; }
 
    
    // Ajoutez ces setters après les getters existants

public void setDate(Date date) { 
    this.date = date; 
}

public void setType(String type) { 
    this.type = type; 
}

public void setIdTransaction(String idTransaction) { 
    this.idTransaction = idTransaction; 
}

public void setNumSource(String numSource) { 
    this.numSource = numSource; 
}

public void setNumDestination(String numDestination) { 
    this.numDestination = numDestination; 
}

public void setMontant(int montant) { 
    this.montant = montant; 
}

public void setFrais(int frais) { 
    this.frais = frais; 
}

public void setRaison(String raison) { 
    this.raison = raison; 
}
}
