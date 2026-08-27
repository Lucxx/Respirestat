# RespireStat

Application Java de visualisation des données de pollution aérienne aux abords des écoles et crèches d'Île-de-France.

---

## 🇫🇷 Français

### 1. Présentation de l'application

RespireStat est une application Java permettant de visualiser les données de pollution aérienne aux abords des écoles et crèches d'Île-de-France. Les données couvrent les polluants NO2, PM10 et PM25 pour les années 2012 à 2017.

### 2. Prérequis

- Java JRE 8 ou supérieur installé sur votre machine
- Le fichier de données : `ecoles-creches-idf.csv`

Pour vérifier que Java est bien installé, ouvrez un terminal et tapez :
```
java -version
```
Si Java n'est pas installé, téléchargez-le sur https://www.java.com

### 3. Lancement de l'application

Double-cliquez sur le fichier `RespireStat.jar` ou lancez la commande suivante dans un terminal :
```
java -jar RespireStat.jar
```

Au démarrage, une boîte de dialogue vous demande d'entrer le chemin du dossier contenant le fichier `ecoles-creches-idf.csv`.

Exemple Windows : `C:\Users\Lucas\eclipse-workspace\RespireStatG6`  
Exemple Mac/Linux : `/home/lucas/eclipse-workspace/RespireStatG6`


Un message de confirmation s'affiche pour indiquer si le fichier a été trouvé. Si ce n'est pas le cas, vérifiez le chemin saisi et recommencez.

### 4. Fonctionnalités

#### F01 — Les établissements les plus pollués
Onglet : **« Les plus pollués »**

Pour chaque polluant (NO2, PM10, PM25) et pour chaque année de 2012 à 2017, ce tableau affiche l'établissement présentant le taux d'exposition le plus élevé. Pour chaque établissement, les informations suivantes sont disponibles :
- Identifiant
- Nom de l'établissement
- Ville
- Département
- Taux de pollution
- Distance au centre de Paris (point kilométrique 0)

#### F02 — Moyenne par ville en 2017
Onglet : **« Moyenne par ville 2017 »**

Ce tableau affiche, pour chaque ville, la moyenne de chaque polluant (NO2, PM10, PM25) sur l'année 2017. Les villes sont triées de la plus polluée à la moins polluée, en fonction de la somme des trois polluants.

#### F03 — Moyenne par département en 2017
Onglet : **« Moyenne par département 2017 »**

Ce tableau affiche, pour chaque département d'Île-de-France, la moyenne de chaque polluant (NO2, PM10, PM25) sur l'année 2017. Les départements sont triés du plus pollué au moins pollué.

#### F04 — Taux d'évolution par département
Onglet : **« Taux d'évolution de tous les établissements de 2012 à 2017 »**

Trois tableaux sont affichés, un par polluant (NO2, PM10, PM25). Chaque tableau indique, pour chaque département, le pourcentage d'évolution de la pollution entre chaque année consécutive :
- 2012 → 2013
- 2013 → 2014
- 2014 → 2015
- 2015 → 2016
- 2016 → 2017

Une valeur positive indique une augmentation de la pollution, une valeur négative indique une diminution.

---

## 🇬🇧 English

### 1. Application Overview

RespireStat is a Java application for visualizing air pollution data near schools and nurseries in the Île-de-France region. The data covers pollutants NO2, PM10, and PM25 for the years 2012 to 2017.

### 2. Requirements

- Java JRE 8 or higher installed on your machine
- The data file: `ecoles-creches-idf.csv`

To verify Java is properly installed, open a terminal and type:
```
java -version
```
If Java is not installed, download it at https://www.java.com

### 3. Launching the Application

Double-click the `RespireStat.jar` file, or run the following command in a terminal:
```
java -jar RespireStat.jar
```

At startup, a dialog box asks you to enter the path to the folder containing the `ecoles-creches-idf.csv` file.

Windows example: `C:\Users\Lucas\Documents\RespireStatG6`  
Mac/Linux example: `/home/lucas/eclipse-workspace/RespireStatG6`

A confirmation message will indicate whether the file was found. If not, check the path and try again.

### 4. Features

#### F01 — Most Polluted Establishments
Tab: **"Les plus pollués"**

For each pollutant (NO2, PM10, PM25) and for each year from 2012 to 2017, this table displays the establishment with the highest exposure rate. The following information is provided for each establishment:
- Identifier
- Establishment name
- City
- Department
- Pollution rate
- Distance to the center of Paris (kilometre point 0)

#### F02 — Average by City in 2017
Tab: **"Moyenne par ville 2017"**

This table displays, for each city, the average of each pollutant (NO2, PM10, PM25) for the year 2017. Cities are sorted from most polluted to least polluted, based on the sum of the three pollutants.

#### F03 — Average by Department in 2017
Tab: **"Moyenne par département 2017"**

This table displays, for each department in Île-de-France, the average of each pollutant (NO2, PM10, PM25) for the year 2017. Departments are sorted from most polluted to least polluted.

#### F04 — Evolution Rate by Department
Tab: **"Taux d'évolution de tous les établissements de 2012 à 2017"**

Three tables are displayed, one per pollutant (NO2, PM10, PM25). Each table shows, for each department, the percentage change in pollution between consecutive years:
- 2012 → 2013
- 2013 → 2014
- 2014 → 2015
- 2015 → 2016
- 2016 → 2017

A positive value indicates an increase in pollution; a negative value indicates a decrease.

---

## Technologies
- Java 8
- Swing (GUI)
- Maven
- OpenCSV
