# Tests et Validation

Cette page contient les cas de tests pour valider le bon fonctionnement de l'application.

## Test 1 : Vérification de la Formule (Exemple de l'Énoncé)

### Données d'Entrée
- Client : ID = 2 (Prenom1 NOM1)
- Montant demandé : 1000 €
- Taux annuel : 1%
- Durée : 12 mois
- Date d'effet : 02/2023

### Résultat Attendu

Mensualité : 83,79 €

Tableau d'amortissement :

| Date    | Capital Remboursé Cumulé | Part des Intérêts |
|---------|--------------------------|-------------------|
| 02/2023 | 82,95                    | 0,83              |
| 03/2023 | 165,97                   | 0,76              |
| 04/2023 | 249,06                   | 0,70              |
| 05/2023 | 332,22                   | 0,63              |
| 06/2023 | 415,45                   | 0,56              |
| 07/2023 | 498,75                   | 0,49              |
| 08/2023 | 582,12                   | 0,42              |
| 09/2023 | 665,56                   | 0,35              |
| 10/2023 | 749,06                   | 0,28              |
| 11/2023 | 832,64                   | 0,21              |
| 12/2023 | 916,28                   | 0,14              |
| 01/2024 | 1000,00                  | 0,07              |

### Validation
- La mensualité doit être exactement 83,79 €
- Le capital remboursé en fin de prêt doit être 1000,00 €
- Les intérêts doivent diminuer chaque mois
- Le capital remboursé cumulé doit augmenter chaque mois

## Test 2 : Prêt de 5000 € à 2,5% sur 24 mois

### Données d'Entrée
- Montant : 5000 €
- Taux : 2,5 %
- Durée : 24 mois
- Date : 01/2024

### Calcul Manuel
```
Taux mensuel = 2,5% / 12 = 0,2083% = 0,002083
Mensualité = 5000 × 0,002083 / (1 - (1,002083)^-24)
Mensualité = 5000 × 0,002083 / (1 - 0,9493)
Mensualité = 5000 × 0,002083 / 0,0507
Mensualité ≈ 217,42 €
```

### Validation
- Mensualité ≈ 217,42 €
- Total remboursé = 217,42 × 24 = 5218,08 €
- Coût du crédit = 5218,08 - 5000 = 218,08 €

## Test 3 : Prêt de 10000 € à 0% sur 12 mois

### Données d'Entrée
- Montant : 10000 €
- Taux : 0 %
- Durée : 12 mois
- Date : 06/2024

### Résultat Attendu
```
Mensualité = 10000 / 12 = 833,33 €
Intérêts = 0 € (pour tous les mois)
Capital remboursé = 833,33 € × numéro du mois
```

### Validation
- Mensualité = 833,33 €
- Tous les intérêts = 0,00 €
- Capital remboursé cumulé au mois 12 = 10000,00 €

## Test 4 : Tri par Montant

### Scénario
Créer 3 prêts :
1. 1000 € - Taux 1% - 12 mois
2. 5000 € - Taux 2,5% - 24 mois
3. 3000 € - Taux 1,5% - 18 mois

### Résultat Attendu (Option 1)
```
1. Prêt de 5000 €
2. Prêt de 3000 €
3. Prêt de 1000 €
```

L'ordre doit être décroissant par montant.

## Test 5 : Tri par Taux

### Même Scénario que Test 4

### Résultat Attendu (Option 2)
```
1. Prêt à 2,5%
2. Prêt à 1,5%
3. Prêt à 1%
```

L'ordre doit être décroissant par taux.

## Test 6 : Filtrage par Date

### Scénario
Créer 3 prêts :
1. Date : 01/2023
2. Date : 02/2023
3. Date : 05/2023

Filtrer entre 01/2023 et 03/2023

### Résultat Attendu
```
Affichage des prêts 1 et 2 uniquement
```

Seuls les prêts entre les deux dates doivent apparaître (bornes incluses).

## Test 7 : Gestion des Erreurs

### Test 7.1 : ID Client Invalide
```
Saisir ID : 99
Résultat attendu : "Client non trouvé."
```

### Test 7.2 : Montant Non Numérique
```
Saisir montant : abc
Résultat attendu : "Veuillez entrer un nombre décimal valide"
```

### Test 7.3 : Date Mal Formatée
```
Saisir date : 2023/02
Résultat attendu : "Erreur de format de date"
```

### Test 7.4 : Choix Menu Invalide
```
Saisir choix : 99
Résultat attendu : "Choix invalide. Veuillez réessayer."
Retour au menu
```

## Test 8 : Vérification des Calculs Détaillés

### Pour le prêt de 1000 € à 1% sur 12 mois

Mois 1 (02/2023) :
```
Capital restant début = 1000,00 €
Taux mensuel = 0,000833
Intérêts = 1000 × 0,000833 = 0,83 €
Capital remboursé = 83,79 - 0,83 = 82,96 €
Capital restant fin = 1000 - 82,96 = 917,04 €
Capital remboursé cumulé = 82,96 €
```
Attendu : Capital cumulé = 82,95 € (arrondi), Intérêts = 0,83 €

Mois 2 (03/2023) :
```
Capital restant début = 917,04 €
Intérêts = 917,04 × 0,000833 = 0,76 €
Capital remboursé = 83,79 - 0,76 = 83,03 €
Capital restant fin = 917,04 - 83,03 = 834,01 €
Capital remboursé cumulé = 82,96 + 83,03 = 165,99 €
```
Attendu : Capital cumulé = 165,97 € (arrondi), Intérêts = 0,76 €

Mois 12 (01/2024) :
```
Capital remboursé cumulé = 1000,00 €
```
Le montant total doit être exactement remboursé.

## Checklist de Validation Complète

### Fonctionnalités
- [ ] Menu s'affiche au démarrage
- [ ] 5 clients sont créés automatiquement
- [ ] Option 1 fonctionne (tri par montant)
- [ ] Option 2 fonctionne (tri par taux)
- [ ] Option 3 fonctionne (filtrage par dates)
- [ ] Option 4 fonctionne (ajout de prêt)
- [ ] Option 5 fonctionne (quitter avec "Au revoir")

### Calculs
- [ ] Mensualité = 83,79 € pour l'exemple type
- [ ] Formule correctement implémentée
- [ ] Intérêts décroissants
- [ ] Capital remboursé croissant
- [ ] Total remboursé = montant emprunté (dernier mois)

### Affichage
- [ ] Format de date : MM/yyyy
- [ ] Format des montants : avec 2 décimales
- [ ] Tableau d'amortissement aligné
- [ ] Messages d'erreur explicites

### Gestion des Erreurs
- [ ] ID client invalide géré
- [ ] Saisie non numérique gérée
- [ ] Date mal formatée gérée
- [ ] Choix menu invalide géré

### Code
- [ ] Compilation sans erreur
- [ ] Aucune erreur d'exécution
- [ ] Classes métier conformes au diagramme
- [ ] Relations Client/Pret correctes
- [ ] Compteurs auto-incrémentés fonctionnels

## Script de Test Automatique (Optionnel)

Pour tester rapidement, créez un fichier test_input.txt :

```
4
2
1000
1
12
02/2023
1
5
```

Puis exécutez :
```bash
java -cp bin com.visiplus.pret_a_la_consommation.App < test_input.txt
```

Cela va :
1. Ajouter un prêt (option 4)
2. Client 2, 1000 €, 1%, 12 mois, 02/2023
3. Afficher les prêts par montant (option 1)
4. Quitter (option 5)

## Résultat Final

L'application doit :
- Compiler sans erreur
- S'exécuter sans planter
- Afficher le menu correctement
- Calculer les mensualités conformément à la formule
- Afficher le tableau d'amortissement exact
- Trier et filtrer les prêts correctement
- Gérer les erreurs de saisie proprement
