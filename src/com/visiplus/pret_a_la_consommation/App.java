package com.visiplus.pret_a_la_consommation;

import com.visiplus.pret_a_la_consommation.business.Client;
import com.visiplus.pret_a_la_consommation.business.Pret;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Classe principale de l'application de gestion de prêts à la consommation
 */
public class App {
    
    private static List<Client> clients = new ArrayList<>();
    private static List<Pret> prets = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Initialisation des clients
        initialiserClients();
        
        // Affichage du menu principal
        afficherMenuPrincipal();
    }
    
    /**
     * Initialise 5 clients au démarrage de l'application
     */
    private static void initialiserClients() {
        clients.add(new Client("NOM0", "Prenom0"));
        clients.add(new Client("NOM1", "Prenom1"));
        clients.add(new Client("NOM2", "Prenom2"));
        clients.add(new Client("NOM3", "Prenom3"));
        clients.add(new Client("NOM4", "Prenom4"));
    }
    
    /**
     * Affiche le menu principal et gère les choix de l'utilisateur
     */
    private static void afficherMenuPrincipal() {
        System.out.println("Bienvenue sur prêt à la consommation.");
        
        boolean continuer = true;
        while (continuer) {
            System.out.println();
            System.out.println("1. Voir tous les prêts triées par montant (du plus élevé au plus petit)");
            System.out.println("2. Voir tous les prêts triées par taux (du plus élevé au plus petit)");
            System.out.println("3. Voir la liste des prêts qui débutent entre deux dates données");
            System.out.println("4. Ajouter un prêt");
            System.out.println("5. Quitter");
            System.out.println();
            System.out.print("Faîtes votre choix : ");
            
            int choix = lireEntier();
            
            switch (choix) {
                case 1:
                    afficherPretsParMontant();
                    break;
                case 2:
                    afficherPretsParTaux();
                    break;
                case 3:
                    afficherPretsEntreDeuxDates();
                    break;
                case 4:
                    ajouterPret();
                    break;
                case 5:
                    System.out.println("Au revoir");
                    continuer = false;
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Affiche tous les prêts triés par montant décroissant
     */
    private static void afficherPretsParMontant() {
        if (prets.isEmpty()) {
            System.out.println("Aucun prêt enregistré.");
            return;
        }
        
        System.out.println("\nPrêts triés par montant (du plus élevé au plus petit) :");
        prets.stream()
            .sorted(Comparator.comparingDouble(Pret::getMontantDemande).reversed())
            .forEach(p -> {
                System.out.printf("ID: %d | Client: %s %s | Montant: %.2f € | Taux: %.2f%% | Durée: %d mois | Date: %s%n",
                    p.getId(),
                    p.getClient().getPrenom(),
                    p.getClient().getNom(),
                    p.getMontantDemande(),
                    p.getTauxAnnuel(),
                    p.getDureeEnMois(),
                    p.getDateSouscription().format(DateTimeFormatter.ofPattern("MM/yyyy")));
            });
    }
    
    /**
     * Affiche tous les prêts triés par taux décroissant
     */
    private static void afficherPretsParTaux() {
        if (prets.isEmpty()) {
            System.out.println("Aucun prêt enregistré.");
            return;
        }
        
        System.out.println("\nPrêts triés par taux (du plus élevé au plus petit) :");
        prets.stream()
            .sorted(Comparator.comparingDouble(Pret::getTauxAnnuel).reversed())
            .forEach(p -> {
                System.out.printf("ID: %d | Client: %s %s | Montant: %.2f € | Taux: %.2f%% | Durée: %d mois | Date: %s%n",
                    p.getId(),
                    p.getClient().getPrenom(),
                    p.getClient().getNom(),
                    p.getMontantDemande(),
                    p.getTauxAnnuel(),
                    p.getDureeEnMois(),
                    p.getDateSouscription().format(DateTimeFormatter.ofPattern("MM/yyyy")));
            });
    }
    
    /**
     * Affiche les prêts dont la date de souscription est comprise entre deux dates
     */
    private static void afficherPretsEntreDeuxDates() {
        if (prets.isEmpty()) {
            System.out.println("Aucun prêt enregistré.");
            return;
        }
        
        System.out.print("Veuillez entrer deux dates séparées par des virgules (format MM/yyyy, MM/yyyy) : ");
        scanner.nextLine(); // Consommer le retour à la ligne
        String input = scanner.nextLine();
        
        try {
            String[] dates = input.split(",");
            if (dates.length != 2) {
                System.out.println("Format invalide. Veuillez entrer deux dates séparées par une virgule.");
                return;
            }
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
            LocalDate date1 = LocalDate.parse(dates[0].trim() + "/01", DateTimeFormatter.ofPattern("MM/yyyy/dd"));
            LocalDate date2 = LocalDate.parse(dates[1].trim() + "/01", DateTimeFormatter.ofPattern("MM/yyyy/dd"));
            
            // S'assurer que date1 est avant date2
            if (date1.isAfter(date2)) {
                LocalDate temp = date1;
                date1 = date2;
                date2 = temp;
            }
            
            final LocalDate dateDebut = date1;
            final LocalDate dateFin = date2;
            
            List<Pret> pretsFiltre = prets.stream()
                .filter(p -> {
                    LocalDate datePret = p.getDateSouscription().toLocalDate();
                    return !datePret.isBefore(dateDebut) && !datePret.isAfter(dateFin);
                })
                .collect(Collectors.toList());
            
            if (pretsFiltre.isEmpty()) {
                System.out.println("Aucun prêt trouvé pour cette période.");
            } else {
                System.out.println("\nPrêts entre " + dates[0].trim() + " et " + dates[1].trim() + " :");
                pretsFiltre.forEach(p -> {
                    System.out.printf("ID: %d | Client: %s %s | Montant: %.2f € | Taux: %.2f%% | Durée: %d mois | Date: %s%n",
                        p.getId(),
                        p.getClient().getPrenom(),
                        p.getClient().getNom(),
                        p.getMontantDemande(),
                        p.getTauxAnnuel(),
                        p.getDureeEnMois(),
                        p.getDateSouscription().format(DateTimeFormatter.ofPattern("MM/yyyy")));
                });
            }
        } catch (Exception e) {
            System.out.println("Erreur de format de date. Veuillez utiliser le format MM/yyyy.");
        }
    }
    
    /**
     * Ajoute un nouveau prêt
     */
    private static void ajouterPret() {
        // Affichage de la liste des clients
        System.out.println();
        for (Client client : clients) {
            System.out.println(client);
        }
        System.out.println();
        
        // Sélection du client
        System.out.print("Veuillez saisir l'id du client concerné : ");
        int idClient = lireEntier();
        
        Client clientSelectionne = clients.stream()
            .filter(c -> c.getId() == idClient)
            .findFirst()
            .orElse(null);
        
        if (clientSelectionne == null) {
            System.out.println("Client non trouvé.");
            return;
        }
        
        // Saisie des informations du prêt
        System.out.print("Veuillez saisir le montant demandé : ");
        double montant = lireDouble();
        
        System.out.print("Veuillez saisir le taux annuel : ");
        double taux = lireDouble();
        
        System.out.print("Veuillez saisir la durée en mois : ");
        int duree = lireEntier();
        
        System.out.print("Veuillez saisir la date d'effet au format MM/yyyy : ");
        scanner.nextLine(); // Consommer le retour à la ligne
        String dateStr = scanner.nextLine();
        
        try {
            // Parser la date au format MM/yyyy
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
            LocalDate dateEffet = LocalDate.parse(dateStr + "/01", DateTimeFormatter.ofPattern("MM/yyyy/dd"));
            LocalDateTime dateSouscription = dateEffet.atStartOfDay();
            
            // Création du prêt
            Pret nouveauPret = new Pret(montant, taux, duree, dateSouscription, clientSelectionne);
            prets.add(nouveauPret);
            
            // Affichage des détails du prêt
            nouveauPret.afficherDetails();
            
        } catch (Exception e) {
            System.out.println("Erreur de format de date. Le prêt n'a pas été créé.");
        }
    }
    
    /**
     * Lit un entier au clavier
     */
    private static int lireEntier() {
        while (!scanner.hasNextInt()) {
            System.out.print("Veuillez entrer un nombre entier valide : ");
            scanner.next();
        }
        int valeur = scanner.nextInt();
        return valeur;
    }
    
    /**
     * Lit un double au clavier
     */
    private static double lireDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Veuillez entrer un nombre décimal valide : ");
            scanner.next();
        }
        double valeur = scanner.nextDouble();
        return valeur;
    }
}
