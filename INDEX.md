# Index de la Documentation

Documentation complète du projet Prêt à la Consommation.

## Démarrage Rapide

Pour lancer l'application immédiatement :

**Windows PowerShell (recommandé)**
```powershell
.\run.ps1
```

**Windows Batch**
```cmd
run.bat
```

**Commandes manuelles**
```bash
javac -encoding UTF-8 -d bin src\com\visiplus\pret_a_la_consommation\business\*.java src\com\visiplus\pret_a_la_consommation\App.java
java -cp bin com.visiplus.pret_a_la_consommation.App
```

## Documentation Disponible

### README.md - Vue d'ensemble
Le point d'entrée du projet. Contient :
- Description générale
- Instructions de lancement
- Organisation du code
- Formule de calcul des mensualités
- Exemples d'utilisation

### GUIDE_UTILISATION.md - Guide détaillé
Guide complet pour utiliser l'application :
- Scénarios d'utilisation pas à pas
- Explications des calculs
- Formats de saisie
- Gestion des erreurs
- Import dans Eclipse

### RESUME_PROJET.md - Checklist technique
Pour vérifier la conformité du projet :
- Liste des fichiers créés
- Fonctionnalités implémentées
- Détails techniques
- Points de vérification

### TESTS_VALIDATION.md - Tests
Cas de tests pour valider l'application :
- Tests de la formule de calcul
- Tests avec différents montants
- Tests de tri et filtrage
- Tests de gestion d'erreurs
- Checklist de validation

### EXEMPLE_SORTIE.md - Démonstration
Exemple complet d'une session d'utilisation avec les résultats attendus.

## Structure du Projet

```
pret_a_la_consommation/
├── src/
│   └── com/visiplus/pret_a_la_consommation/
│       ├── App.java              (point d'entrée)
│       └── business/
│           ├── Client.java
│           ├── Pret.java
│           └── Mensualite.java
├── bin/                          (fichiers compilés)
├── run.ps1                       (script PowerShell)
├── run.bat                       (script Batch)
└── documentation .md
```

## Classes Principales

| Classe | Fichier | Description |
|--------|---------|-------------|
| App | App.java | Classe principale avec le menu interactif |
| Client | Client.java | Gestion des clients |
| Pret | Pret.java | Calcul des prêts et génération des mensualités |
| Mensualite | Mensualite.java | Représentation d'une échéance mensuelle |

## Fonctionnalités

Le menu de l'application propose 5 options :

1. **Tri par montant** - Affiche les prêts du plus élevé au plus petit
2. **Tri par taux** - Affiche les prêts par taux décroissant
3. **Filtrage par dates** - Affiche les prêts entre deux dates
4. **Ajout de prêt** - Crée un nouveau prêt avec calcul automatique
5. **Quitter** - Ferme l'application

## Calculs Automatiques

- Mensualité calculée selon la formule officielle
- Génération du tableau d'amortissement complet
- Répartition intérêts/capital pour chaque mois
- Capital remboursé cumulé

## Aide

### Problème de compilation ?
Vérifiez que Java est installé :
```bash
java -version
javac -version
```

### Problème d'encodage ?
Utilisez toujours l'option `-encoding UTF-8` lors de la compilation

### Erreur au lancement ?
Assurez-vous d'être dans le bon répertoire

### Résultats différents de l'attendu ?
Consultez TESTS_VALIDATION.md pour vérifier vos calculs

## Parcours Recommandé

### Pour comprendre le projet
1. Lisez README.md
2. Parcourez le code source dans src/
3. Lancez l'application

### Pour utiliser l'application
1. Lancez avec run.ps1 ou run.bat
2. Suivez GUIDE_UTILISATION.md
3. Testez les différentes fonctionnalités

### Pour valider
1. Vérifiez RESUME_PROJET.md
2. Exécutez les tests de TESTS_VALIDATION.md
3. Comparez avec EXEMPLE_SORTIE.md
