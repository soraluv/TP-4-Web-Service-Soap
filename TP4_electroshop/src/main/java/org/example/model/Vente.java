package org.example.model;

import java.util.Date;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Vente {
    private String magasin;
    private String produit;
    private int quantite;
    @SuppressWarnings("unused")
    private double prixUnitaire;
    private Date dateVente;
    private double montantTotal;

    public Vente() {}
    public Vente(String magasin, String produit, int quantite, double prixUnitaire, Date dateVente) {
        this.magasin = magasin;
        this.produit = produit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.dateVente = dateVente;
        this.montantTotal = quantite * prixUnitaire;
    }

    // Getters et Setters
    public String getMagasin() { return magasin; }
    public String getProduit() { return produit; }
    public double getMontantTotal() { return montantTotal; }
    public Date getDateVente() { return dateVente; }
}