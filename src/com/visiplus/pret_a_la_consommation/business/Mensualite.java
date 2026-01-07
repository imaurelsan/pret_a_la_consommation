package com.visiplus.pret_a_la_consommation.business;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Classe représentant une mensualité
 */
public class Mensualite {
    private Long id;
    private LocalDate datePrelevement;
    private double partInteretsRembourses;
    private double partCapitalRembourse;
    private static Long compteur = 0L;
    
    /**
     * Constructeur
     * @param datePrelevement la date de prélèvement
     * @param partCapitalRembourse le capital remboursé cumulé
     * @param partInteretsRembourses la part des intérêts
     */
    public Mensualite(LocalDate datePrelevement, double partCapitalRembourse, double partInteretsRembourses) {
        this.id = ++compteur;
        this.datePrelevement = datePrelevement;
        this.partCapitalRembourse = partCapitalRembourse;
        this.partInteretsRembourses = partInteretsRembourses;
    }
    
    // Getters et setters
    public Long getId() {
        return id;
    }
    
    public LocalDate getDatePrelevement() {
        return datePrelevement;
    }
    
    public void setDatePrelevement(LocalDate datePrelevement) {
        this.datePrelevement = datePrelevement;
    }
    
    public double getPartInteretsRembourses() {
        return partInteretsRembourses;
    }
    
    public void setPartInteretsRembourses(double partInteretsRembourses) {
        this.partInteretsRembourses = partInteretsRembourses;
    }
    
    public double getPartCapitalRembourse() {
        return partCapitalRembourse;
    }
    
    public void setPartCapitalRembourse(double partCapitalRembourse) {
        this.partCapitalRembourse = partCapitalRembourse;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
        return String.format("%s\t%.2f\t%.2f", 
            datePrelevement.format(formatter), 
            partCapitalRembourse, 
            partInteretsRembourses);
    }
}
