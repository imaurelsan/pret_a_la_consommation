package com.visiplus.pret_a_la_consommation.business;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un client
 */
public class Client {
    private Long id;
    private String nom;
    private String prenom;
    private static Long compteur = 0L;
    private List<Pret> prets;
    
    /**
     * Constructeur
     * @param nom le nom du client
     * @param prenom le prénom du client
     */
    public Client(String nom, String prenom) {
        this.id = ++compteur;
        this.nom = nom;
        this.prenom = prenom;
        this.prets = new ArrayList<>();
    }
    
    /**
     * Ajoute un prêt à la liste des prêts du client
     * @param pret le prêt à ajouter
     */
    public void ajouterPret(Pret pret) {
        if (!this.prets.contains(pret)) {
            this.prets.add(pret);
        }
    }
    
    // Getters et setters
    public Long getId() {
        return id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public List<Pret> getPrets() {
        return prets;
    }
    
    @Override
    public String toString() {
        return id + ". " + nom + " " + prenom;
    }
}
