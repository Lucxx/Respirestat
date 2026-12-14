# RespireStat — Documentation du projet

> Application de bureau Java qui exploite les relevés de pollution de l'air autour des écoles et crèches d'Île-de-France pour produire des statistiques lisibles : établissements les plus exposés, moyennes par ville et par département, évolution sur six ans.

| | |
|---|---|
| **Type de projet** | Projet pédagogique en équipe (groupe 6, BTS SIO option SLAM) |
| **Période** | 14/03/2026 → 14/04/2026 |
| **Technologies** | Java 8, Swing (interface graphique), Maven, OpenCSV 4.0 |
| **Environnement** | Eclipse IDE |
| **Gestion de versions** | GitLab (dépôt d'équipe), GitHub (copie personnelle) |
| **Livrables** | Code source, exécutable `RespireStat.jar`, documentation technique et manuel utilisateur |
| **Compétences BTS mobilisées** | Travailler en mode projet · Mettre à disposition des utilisateurs un service informatique |

---

## 1. Contexte et besoin

Un jeu de données public recense, pour **12 530 établissements scolaires** (écoles, collèges, lycées et crèches) d'Île-de-France, l'exposition moyenne annuelle à trois polluants de l'air entre **2012 et 2017** :

| Polluant | Description |
|---|---|
| **NO2** | Dioxyde d'azote, principalement issu du trafic routier |
| **PM10** | Particules fines de diamètre inférieur à 10 µm |
| **PM2.5** | Particules très fines de diamètre inférieur à 2,5 µm |

Le fichier brut (un CSV de 25 colonnes) est inexploitable tel quel par un utilisateur non technique. **L'objectif est de fournir une application simple qui calcule et affiche automatiquement les indicateurs utiles** à une collectivité ou à des parents d'élèves.

### Structure du fichier source `ecoles-creches-idf.csv`

| Colonnes | Contenu |
|---|---|
| `ID`, `nom` | Identifiant (UAI) et nom de l'établissement |
| `departement`, `ville`, `CP` | Localisation administrative |
| `type` | `primaire` ou `secondaire` |
| `NO2_2012` … `NO2_2017` | Exposition au NO2 par année (µg/m³) |
| `PM10_2012` … `PM10_2017` | Exposition aux PM10 par année |
| `PM25_2012` … `PM25_2017` | Exposition aux PM2.5 par année |
| `geometry` | Coordonnées GPS au format `c(longitude, latitude)` |

Volume : 12 530 établissements, 1 165 villes, 8 départements (75, 77, 78, 91, 92, 93, 94, 95).

## 2. Fonctionnalités

Au lancement, l'application demande le dossier qui contient le fichier CSV, vérifie sa présence, charge les données puis affiche une fenêtre à onglets.

| Réf. | Onglet | Ce qui est affiché | Règle de calcul |
|---|---|---|---|
| — | **Accueil** | Message de bienvenue et chemin du fichier chargé | — |
| **F01** | **Les plus pollués** | Pour chaque année de 2012 à 2017, l'établissement le plus exposé à chacun des 3 polluants : identifiant, nom, ville, département, taux, distance au centre de Paris | Recherche du maximum sur la liste ; distance calculée avec la formule de Haversine |
| **F02** | **Moyenne par ville 2017** | Moyenne de chaque polluant pour chaque ville en 2017 | Somme des taux des établissements de la ville ÷ nombre d'établissements de la ville |
| **F03** | **Moyenne par département 2017** | Moyenne de chaque polluant par département en 2017, du plus au moins pollué | Moyenne par département, tri décroissant sur la somme NO2 + PM10 + PM2.5 |
| **F04** | **Taux d'évolution 2012 → 2017** | Un tableau par polluant : pour chaque département, la variation en % d'une année sur l'autre | `(moyenne année N+1 − moyenne année N) ÷ moyenne année N × 100` |

Une valeur négative en F04 signifie que la pollution a **baissé**. Entre 2012 et 2017, les trois polluants baissent dans les 8 départements (de −6 % à −19 % pour le NO2, autour de −20 % pour les particules), même si certaines années connaissent une hausse ponctuelle (2015 notamment).

## 3. Architecture

### 3.1 Découpage MVC

Le code est organisé en trois paquetages selon le patron **Modèle – Vue – Contrôleur** :

```text
src/
├── model/                  Les données métier
│   ├── Etablissement.java  Un établissement et ses 18 mesures de pollution
│   ├── Lieu.java           Code postal, département, ville
│   ├── CoordGPS.java       Latitude, longitude et calcul de distance
│   └── Type.java           Énumération PRIMAIRE / SECONDAIRE
├── controleur/             Le chargement et les calculs
│   ├── ConvertCSV.java     Lecture du CSV et construction des listes
│   └── StatEtab.java       Algorithmes statistiques (maximum, moyennes)
└── vue/                    L'interface Swing
    ├── RespireStat.java    Point d'entrée (main)
    ├── FenetrePrincipale.java  Fenêtre, saisie du chemin, onglets
    ├── TableauStat1.java   Modèle de tableau F01
    ├── TableauStat2.java   Modèle de tableau F02
    ├── TableauStat3.java   Modèle de tableau F03
    ├── TableauStat4.java   Modèle de tableau F04
    └── QuitterAction.java  Action « Quitter »
```

Chaque tableau de la vue hérite de `AbstractTableModel` : la vue ne fait que **présenter** des données calculées par le contrôleur, ce qui permet de changer l'affichage sans toucher aux calculs.

### 3.2 Diagramme de classes

```mermaid
classDiagram
    direction LR
    class Etablissement {
        -String identifiant
        -String nomEtablissement
        -Lieu lieu
        -Type type
        -CoordGPS coordonnees
        -Map~Integer,Double~ polluStatNO2
        -Map~Integer,Double~ polluStatPM10
        -Map~Integer,Double~ polluStatPM25
        +Etablissement(String[] ligneCsv)
        +getPollutionNO2(int annee) double
        +getPollutionPM10(int annee) double
        +getPollutionPM25(int annee) double
    }
    class Lieu {
        -String codePostal
        -String departement
        -String ville
        +equals(Object) boolean
    }
    class CoordGPS {
        -double latitude
        -double longitude
        +CoordGPS(String geometry)
        +distanceTo(CoordGPS autre) double
    }
    class Type {
        <<enumeration>>
        PRIMAIRE
        SECONDAIRE
    }
    class ConvertCSV {
        +ArrayList~Etablissement~ listeEtab$
        +ArrayList~String~ listeVilles$
        +ArrayList~String~ listeDepartements$
        +chargerEtablissements(String fichier)$
    }
    class StatEtab {
        +getPlusPolluantNO2(liste, annee)$ Etablissement
        +getMoyennePolluantNO2Ville(liste, ville, annee)$ double
        +getMoyennePolluantNO2Dpt(liste, dpt, annee)$ double
        ...idem PM10 et PM25
    }
    Etablissement *-- Lieu
    Etablissement *-- CoordGPS
    Etablissement --> Type
    ConvertCSV ..> Etablissement : crée
    StatEtab ..> Etablissement : calcule sur
```

### 3.3 Déroulement d'une exécution

```mermaid
sequenceDiagram
    actor U as Utilisateur
    participant F as FenetrePrincipale
    participant C as ConvertCSV
    participant S as StatEtab
    participant T as TableauStat1..4

    U->>F: Lance RespireStat.jar
    F->>U: Demande le dossier du CSV
    U->>F: Saisit le chemin
    F->>F: Vérifie que le fichier existe (sinon redemande)
    F->>C: chargerEtablissements(chemin)
    C->>C: Lit chaque ligne, crée un Etablissement, remplit les listes de villes et départements
    F->>S: Calcule maxima et moyennes
    S-->>F: Résultats
    F->>T: Construit les modèles de tableaux
    F->>U: Affiche la fenêtre à onglets
```

## 4. Points techniques notables

### Modélisation des mesures

Chaque établissement stocke ses mesures dans trois `Map<Integer, Double>` dont la clé est l'année. Accéder à une mesure revient à écrire `etab.getPollutionNO2(2017)` : le code reste lisible et une année supplémentaire ne demanderait pas de nouvel attribut.

### Lecture du fichier

La bibliothèque **OpenCSV** (déclarée dans `pom.xml`, gérée par Maven) découpe correctement les lignes, y compris les noms d'établissements qui contiennent des virgules et la colonne `geometry` entre guillemets. La ligne d'en-tête est ignorée.

### Distance au centre de Paris

La classe `CoordGPS` extrait la longitude et la latitude du champ `geometry`, puis calcule la distance au point zéro de Paris avec la **formule de Haversine** (distance sur une sphère de rayon 6 371 km), arrondie à deux décimales.

### Tri des résultats

Les villes et départements sont triés avec un `Comparator` sur la somme des trois polluants, dans l'ordre décroissant.

## 5. Installation et utilisation

### Prérequis

- Java 8 (JRE) ou supérieur : vérifier avec `java -version`.
- Le fichier `ecoles-creches-idf.csv`.

### Lancer l'application

```bash
java -jar RespireStat.jar
```

À l'invite, saisir le **dossier** (et non le fichier) qui contient `ecoles-creches-idf.csv`, par exemple `C:\Users\Lucas\RespireStat`. Un message confirme si le fichier a été trouvé.

### Compiler depuis les sources

```bash
mvn clean package
```

Ou, dans Eclipse : *Import > Existing Maven Project*, puis exécuter `vue.RespireStat`.

## 6. Organisation du travail en équipe

Le projet a été réalisé en groupe, avec un dépôt GitLab commun. Les fonctionnalités F01 à F04 ont été réparties entre les membres, et le code est documenté en Javadoc (auteur de chaque méthode indiqué).

**Ma contribution :** _[à compléter : les fonctionnalités, classes ou tâches dont tu étais responsable]_

## 7. Bilan

### Ce que le projet m'a apporté

- Concevoir une architecture objet (classes, composition, énumération) à partir d'un jeu de données réel.
- Séparer données, traitements et affichage avec le patron MVC.
- Écrire des algorithmes de calcul (maximum, moyenne, taux d'évolution) et les vérifier.
- Utiliser une bibliothèque externe avec Maven.
- Construire une interface graphique avec Swing (`JTabbedPane`, `JTable`, `AbstractTableModel`).

### Limites connues et évolutions possibles

- **Moyenne par département (F03)** : la méthode `getMoyennePolluant…Dpt` divise la somme par le nombre **total** d'établissements au lieu du nombre d'établissements **du département**. Les valeurs affichées sont donc trop faibles (par exemple 6,57 au lieu de 38,95 µg/m³ de NO2 pour Paris en 2017) et le classement fait paraître plus pollués les départements qui comptent le plus d'établissements. Le taux d'évolution (F04) n'est pas touché, car l'erreur s'annule dans le rapport. Correction : compter les établissements du département, comme dans la moyenne par ville.
- **Tri par ville (F02)** : la liste triée `villesTrie` est construite mais l'affichage lit encore la liste non triée `ConvertCSV.listeVilles`. Correction : utiliser `villesTrie` dans `getValueAt`.
- **Bouton Annuler** à l'invite du chemin : il relance la question au lieu de quitter l'application.
- **Code dupliqué** : les méthodes NO2, PM10 et PM2.5 sont identiques ; on pourrait passer le polluant en paramètre (énumération `Polluant`).
- **Tests** : ajouter des tests unitaires JUnit sur `StatEtab` avec un petit jeu de données dont on connaît les résultats.
- **Évolutions** : choix de l'année pour F02 et F03, graphiques d'évolution, carte des établissements à partir des coordonnées GPS, export des tableaux en CSV.
