# Gestionnaire de Prêts à la Consommation

Projet Java SE réalisé dans le cadre de ma formation. L'objectif était de créer une application en ligne de commande permettant de calculer et gérer des prêts à la consommation.

## Pourquoi ce projet ?

J'ai développé cette application pour mettre en pratique mes connaissances en Java, notamment :
- La POO (Programmation Orientée Objet)
- La manipulation des collections
- Les calculs financiers (formule des mensualités)
- La gestion des dates avec l'API Java Time

Le principe est simple : l'utilisateur peut créer des prêts pour différents clients, et l'application calcule automatiquement les mensualités ainsi que la répartition capital/intérêts mois par mois.

## Comment ça marche ?

L'application utilise la formule classique de calcul des mensualités :

```
mensualité = montant × (taux_mensuel / (1 - (1 + taux_mensuel)^-n))
```

Ce qui est intéressant, c'est que les intérêts diminuent progressivement tandis que la part du capital remboursé augmente, tout en gardant une mensualité fixe.

## Lancer l'application

C'est assez simple, il y a deux scripts qui automatisent la compilation et le lancement :

**Sous PowerShell :**
```powershell
.\run.ps1
```

**Ou avec le batch classique :**
```cmd
run.bat
```

Si vous préférez faire manuellement :
```bash
# Compiler
javac -encoding UTF-8 -d bin src/com/visiplus/pret_a_la_consommation/business/*.java src/com/visiplus/pret_a_la_consommation/App.java

# Lancer
java -cp bin com.visiplus.pret_a_la_consommation.App
```

## Fonctionnalités

L'application propose un menu avec plusieurs options :

1. Afficher tous les prêts triés par montant (du plus gros au plus petit)
2. Afficher tous les prêts triés par taux d'intérêt
3. Filtrer les prêts par période (entre deux dates)
4. Créer un nouveau prêt
5. Quitter

## Organisation du code

## Organisation du code

J'ai structuré le projet de manière assez classique avec un package `business` pour les classes métier :

```
src/
└── com/visiplus/pret_a_la_consommation/
    ├── App.java              (point d'entrée, contient le menu)
    └── business/
        ├── Client.java       (représente un client)
        ├── Pret.java         (gère les prêts et calculs)
        └── Mensualite.java   (représente une échéance)
```

### Les classes principales

**Client** : Contient les infos de base (nom, prénom) et la liste de ses prêts. L'ID s'incrémente automatiquement.

**Pret** : C'est là que se passe toute la magie ! Cette classe :
- Calcule automatiquement la mensualité dès qu'on crée un prêt
- Génère toutes les échéances (mensualités) avec la répartition capital/intérêts
- Stocke les infos du prêt (montant, taux, durée, etc.)

**Mensualite** : Représente une échéance mensuelle avec sa date, le capital remboursé (cumulé) et les intérêts du mois.

## Exemple concret

Si je crée un prêt de 1000€ sur 12 mois à 1% :

```
Mensualité calculée : 83,79 €

Date       Capital remboursé (cumulé)    Intérêts du mois
02/2023    82,95 €                       0,83 €
03/2023    165,97 €                      0,76 €
04/2023    249,06 €                      0,70 €
...
01/2024    1000,00 €                     0,07 €
```

On voit bien que les intérêts baissent progressivement (de 0,83€ à 0,07€) tandis que le capital remboursé augmente jusqu'à atteindre 1000€.

## Points techniques

Quelques choix d'implémentation :

- **Stream API** : J'ai utilisé les streams pour les tris et filtres, c'est plus propre que des boucles
- **LocalDate/LocalDateTime** : Pour la gestion des dates (fini les vieux `Date` et `Calendar`)
- **Format des dates** : MM/yyyy (exemple : 02/2023)
- **Compteurs auto-incrémentés** : Chaque classe a un compteur static pour générer les IDs

Au démarrage, l'appli crée automatiquement 5 clients de test (NOM0 à NOM4) histoire d'avoir quelque chose à manipuler tout de suite.

## Import dans Eclipse

Si vous voulez ouvrir le projet dans Eclipse :
1. File → Import → Existing Projects into Workspace
2. Sélectionner le dossier du projet
3. Finish

Les fichiers `.project` et `.classpath` sont déjà configurés.

## Documentation

Si vous voulez plus de détails, j'ai créé quelques docs supplémentaires :
- `GUIDE_UTILISATION.md` : Guide pas à pas pour utiliser l'appli
- `TESTS_VALIDATION.md` : Cas de tests avec les résultats attendus
- `EXEMPLE_SORTIE.md` : Exemple complet d'une session

## Bugs connus / Améliorations possibles

Pour l'instant tout fonctionne correctement, mais il y a des choses qui pourraient être ajoutées :
- Sauvegarder les prêts dans un fichier (là tout est perdu en fermant l'appli)
- Ajouter une vraie gestion d'erreurs plus robuste
- Permettre de modifier ou supprimer un prêt existant
- Export du tableau d'amortissement en CSV ou PDF

## Licence

Projet réalisé dans un cadre pédagogique. Libre d'utilisation.
