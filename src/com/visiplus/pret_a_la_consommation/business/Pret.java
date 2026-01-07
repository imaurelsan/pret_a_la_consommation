package com.visiplus.pret_a_la_consommation.business;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un prêt à la consommation
 */
public class Pret {
    private Long id;
    private double montantDemande;
    private double montantMensualite;
    private LocalDateTime dateSouscription;
    private int dureeEnMois;
    private double tauxAnnuel;
    private String observations;
    private static Long compteur = 0L;
    private List<Mensualite> mensualites;
    private Client client;
    
    /**
     * Constructeur
     * @param montantDemande le montant demandé
     * @param tauxAnnuel le taux annuel (en pourcentage, ex: 1 pour 1%)
     * @param dureeEnMois la durée en mois
     * @param dateSouscription la date de souscription
     * @param client le client concerné
     */
    public Pret(double montantDemande, double tauxAnnuel, int dureeEnMois, 
                LocalDateTime dateSouscription, Client client) {
        this.id = ++compteur;
        this.montantDemande = montantDemande;
        this.tauxAnnuel = tauxAnnuel;
        this.dureeEnMois = dureeEnMois;
        this.dateSouscription = dateSouscription;
        this.client = client;
        this.mensualites = new ArrayList<>();
        this.observations = "";
        
        // Calcul du montant de la mensualité
        calculerMontantMensualite();
        
        // Génération des mensualités
        genererMensualites();
        
        // Ajout du prêt au client
        client.ajouterPret(this);
    }
    
    /**
     * Calcule le montant de la mensualité selon la formule :
     * montantMensualite = montantDemande x tauxMensuel / (1 - (1+tauxMensuel)^-n)
     */
    private void calculerMontantMensualite() {
        // Conversion du taux annuel en taux mensuel
        double tauxMensuel = (tauxAnnuel / 100) / 12;
        
        if (tauxMensuel == 0) {
            // Si le taux est nul, pas d'intérêts
            this.montantMensualite = montantDemande / dureeEnMois;
        } else {
            // Application de la formule
            this.montantMensualite = montantDemande * tauxMensuel / 
                (1 - Math.pow(1 + tauxMensuel, -dureeEnMois));
        }
    }
    
    /**
     * Génère les mensualités avec le calcul des intérêts et du capital remboursé
     */
    private void genererMensualites() {
        double tauxMensuel = (tauxAnnuel / 100) / 12;
        double capitalRestantDu = montantDemande;
        double capitalRembourse = 0;
        
        LocalDate datePrelevement = dateSouscription.toLocalDate();
        
        for (int i = 0; i < dureeEnMois; i++) {
            // Calcul de la part des intérêts pour ce mois
            double interets = capitalRestantDu * tauxMensuel;
            
            // Calcul de la part du capital remboursé ce mois
            double capitalMois = montantMensualite - interets;
            
            // Mise à jour du capital remboursé cumulé
            capitalRembourse += capitalMois;
            
            // Mise à jour du capital restant dû
            capitalRestantDu -= capitalMois;
            
            // Création de la mensualité (avec capital remboursé cumulé et intérêts du mois)
            Mensualite mensualite = new Mensualite(datePrelevement, capitalRembourse, interets);
            mensualites.add(mensualite);
            
            // Passage au mois suivant
            datePrelevement = datePrelevement.plusMonths(1);
        }
    }
    
    /**
     * Affiche les détails du prêt
     */
    public void afficherDetails() {
        System.out.printf("Voici les détails du prêt : id : %d, client : %s %s, montant emprunté : %,.2f, mensualité : %.2f%n",
            id, client.getPrenom(), client.getNom(), montantDemande, montantMensualite);
        System.out.println("Date\t\tCapital remboursé\tPart des intérêts");
        for (Mensualite m : mensualites) {
            System.out.println(m);
        }
    }
    
    // Getters et setters
    public Long getId() {
        return id;
    }
    
    public double getMontantDemande() {
        return montantDemande;
    }
    
    public void setMontantDemande(double montantDemande) {
        this.montantDemande = montantDemande;
    }
    
    public double getMontantMensualite() {
        return montantMensualite;
    }
    
    public LocalDateTime getDateSouscription() {
        return dateSouscription;
    }
    
    public void setDateSouscription(LocalDateTime dateSouscription) {
        this.dateSouscription = dateSouscription;
    }
    
    public int getDureeEnMois() {
        return dureeEnMois;
    }
    
    public void setDureeEnMois(int dureeEnMois) {
        this.dureeEnMois = dureeEnMois;
    }
    
    public double getTauxAnnuel() {
        return tauxAnnuel;
    }
    
    public void setTauxAnnuel(double tauxAnnuel) {
        this.tauxAnnuel = tauxAnnuel;
    }
    
    public String getObservations() {
        return observations;
    }
    
    public void setObservations(String observations) {
        this.observations = observations;
    }
    
    public List<Mensualite> getMensualites() {
        return mensualites;
    }
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
}
