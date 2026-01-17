# Energy City - Jeu de Gestion d'Énergie

## Membre du groupe
- NOYOULIWA Essowaza Victoire
- AGBODJAN Komivi

## I - Méthodologie de Travail et Répartition des Tâches

Le développement de ce projet a été réalisé en binôme. Chaque étape a nécessité des discussions et des décisions conjointes, bien que les contributions aient varié selon les phases du projet. Chaque partie est précéder par un brain storming entre les deux binômes.

### 1- Phase de Conception
- **AGBODJAN Komivi** a proposé un premier modèle de classes UML
- Le modèle a été affiné et validé conjointement avec **NOYOULIWA Essowaza Victoire**

**Modèle statique de base réalisé conjointement :**

![Modèle UML de base](based_static_model.jpeg)


### 2 -  Développement des Modèles (package `energycity.models`)
- Travail en binôme sur l'ordinateur d'**AGBODJAN**
- Programmation par pair : l'un écrivait le code pendant que l'autre effectuait des recherches pour résoudre les blocages
- Itérations successives pour ajouter de nouveaux attributs et méthodes selon l'évolution des besoins

### 3 - Développement des Contrôleurs (package `energycity.controllers`)
- Travail en binôme sur l'ordinateur de **NOYOULIWA**
- Même approche collaborative avec alternance des rôles

### 4 - Développement des Vues (package `energycity.views`)
- **AGBODJAN** a initié l'implémentation de l'interface graphique
- **NOYOULIWA** a poursuivi et finalisé la construction de l'interface
- Recherches conjointes sur les composants Swing et les solutions techniques

### 5 - Rédaction de la Documentation
- Documentation rédigée conjointement par **NOYOULIWA** et **AGBODJAN**

### Outils et Environnement
Le projet a été développé en collaboration directe avec partage de projet et de sessions de programmation par pair, ce qui a permis une communication continue et une résolution des problèmes. L'IDE NetBeans a été utilisé pour le développement Java avec l'interface graphique Swing.


# II - Le Projet

## A  - Description

Energy City est un jeu de simulation et de gestion où vous incarnez le gestionnaire de production et de distribution d'énergie électrique de la ville de Lomé. Votre mission : maintenir un approvisionnement énergétique stable tout en gérant vos ressources financières et en gardant les habitants satisfaits.

## B - Structure des Fichiers
```
simcityBuilditV1/
├── src/
│   ├── energycity/
│   │   ├── controllers/
│   │   │   ├── GameController.java
│   │   │   ├── TimeController.java
│   │   │   └── ConstructionController.java
│   │   ├── models/
│   │   │   ├── Game.java
│   │   │   ├── City.java
│   │   │   ├── GameState.java
│   │   │   ├── GameStatus.java
│   │   │   ├── PowerPlant.java
│   │   │   ├── PowerPlantType.java
│   │   │   ├── Residence.java
│   │   │   ├── ResidenceLevel.java
│   │   │   ├── Constants.java
│   │   │   └── RandomUtils.java
│   │   └── views/
│   │       ├── MainView.java
│   │       ├── CityView.java
│   │       ├── ControlPanel.java
│   │       ├── InfoPanel.java
│   │       ├── StatsPanel.java
│   │       ├── PowerPlantComponent.java
│   │       ├── ResidenceComponent.java
│   │       ├── UpgradeDialog.java
│   │       ├── PowerShutdownDialog.java
│   │       ├── DialogUtils.java
│   │       └── WrapLayout.java
│   └── simcitybuilditv1/
│       └── SimcityBuilditV1.java
├── build.xml
├── manifest.mf
└── README.md
```



## C - Technologies Utilisées

- **Java** : Langage principal
- **Swing** : Interface graphique
- **NetBeans** : IDE de développement
- **Architecture MVC** : Pattern de conception

# III - Architecture du Projet
Le projet suit strictement l'architecture **MVC (Modèle-Vue-Contrôleur)** :

## A - Modèle (`energycity.models`)
Contient toute la logique métier et les données du jeu.

- **`Game.java`** : Classe principale gérant la simulation complète
  - Coordonne les cycles de jeu
  - Gère la distribution d'énergie
  - Calcule le bonheur global
  - Déclenche les événements aléatoires
  
- **`City.java`** : Représente la ville
  - Gère les centrales électriques
  - Gère les résidences
  - Calcule la  production et la demande totale
  - Calcule l'énergie disponible

- **`GameState.java`** : État du jeu
  - Argent disponible
  - Cycle actuel
  - Statut (RUNNING, PAUSED, GAME_OVER)
  - Méthodes de gestion de l'argent

- **`PowerPlant.java`** : Centrale électrique
  - Type (Charbon, Solaire, Éolien)
  - Niveau (1 à 5)
  - Production d'énergie
  - Coûts d'exploitation
  - État actif/inactif

- **`PowerPlantType.java`** : Enum des types de centrales
  - Charbon : Production élevée, coût d'exploitation élevé
  - Solaire : Production moyenne, coût d'exploitation faible
  - Éolien : Production moyenne, coût d'exploitation moyen

- **`Residence.java`** : Résidence
  - Niveau (Petite maison, Appartement, Gratte-ciel)
  - Demande énergétique
  - Pouvoir d'achat
  - Bonheur individuel (0-100%)
  - État de satisfaction énergétique

- **`ResidenceLevel.java`** : Enum des niveaux de résidences
  - SMALL_HOUSE : 50-80 kW, 20-40$
  - APARTMENT : 100-150 kW, 50-80$
  - SKYSCRAPER : 200-300 kW, 100-150$

- **`Constants.java`** : Constantes du jeu
  - Argent initial : 7 000$
  - Seuil de bonheur minimum : 20%
  - Multiplicateurs de production et coûts
  - Résidences initiales : 3

- **`RandomUtils.java`** : Utilitaires pour l'aléatoire

## B - Contrôleur (`energycity.controllers`)
Fait le lien entre le modèle et la vue.

- **`GameController.java`** : Contrôleur principal
  - Coordonne toutes les actions du joueur
  - Gère les dialogues (amélioration, shutdown)
  - Implémente ViewUpdateListener pour les notifications
  - Délègue aux contrôleurs spécialisés

- **`TimeController.java`** : Gestion du temps
  - Cycles automatiques (chaque cycle représente une semaine)
  - Avancement manuel
  - Contrôle de la vitesse

- **`ConstructionController.java`** : Gestion des constructions
  - Construction de centrales
  - Construction de résidences
  - Amélioration de centrales
  - Validation des ressources

## C - Vue (`energycity.views`)
Interface graphique Swing.

- **`MainView.java`** : Fenêtre principale
  - Layout BorderLayout
  - Intègre tous les panneaux
  - Timer de rafraîchissement automatique toutes les 500ms
  - Dialogue de fin de partie

- **`CityView.java`** : Vue de la ville au centre
  - Affichage des centrales électriques
  - Affichage des résidences
  - Détection des resets pour synchronisation
  - Légende visuelle

- **`ControlPanel.java`** : Panneau de contrôle à gauche
  - Boutons de Pause/Reprendre
  - Bouton Réinitialiser
  - Boutons construction de centrales
  - Calcul automatique de la couleur du texte

- **`InfoPanel.java`** : Panneau d'informations à droite
  - Informations énergétiques
  - Informations de bonheur

- **`StatsPanel.java`** : Panneau de statistiques
  - Statistiques détaillées
  - Barres de progression

- **`PowerPlantComponent.java`** : Composant visuel de centrale
  - Affichage du type et niveau
  - Code couleur selon le type
  - Clic pour ouvrir dialogue d'amélioration
  - État actif/inactif (on met les centrale en gris)

- **`ResidenceComponent.java`** : Composant visuel de résidence
  - Code couleur : vert (satisfaite) / rouge (non satisfaite)
  - Bouton de service d'électricité
  - Tooltip informatif

- **`UpgradeDialog.java`** : Dialogue d'amélioration
  - Informations actuelles de la centrale
  - Coût d'amélioration
  - Nouvelle production
  - Boutons Améliorer/Annuler

- **`PowerShutdownDialog.java`** : Dialogue d'arrêt de centrales
  - Liste des centrales arrêtées
  - Impact sur les résidences
  - Conseils pour le joueur

- **`DialogUtils.java`** : Utilitaires pour dialogues uniformisés
  - showErrorDialog() : Dialogues d'erreur
  - Style cohérent
  - Taille standardisée (400x250)

# IV - Comment Jouer

## A - Démarrage du Jeu

1. Lancez le jeu via `SimcityBuilditV1.java`
2. La ville démarre avec :
   - 7 000$ d'argent
   - 3 résidences aléatoires
   - Aucune centrale électrique
   - Le temps avance automatiquement (10 seconde par cycle et un cycle correspond à une semaine)

## B -  Actions Disponibles

### 1. **Construction de Centrales Électriques**
Vous pouvez construire différentes centrales électrique pour alimenter la ville:
- **Centrale à charbon** qui coûte 5 000$ pour la construction
  - Production : 500 kW de base
  - Coût d'exploitation : 120$/cycle
  - Avantage : Production élevée
  - Inconvénient : Coût d'exploitation élevé

- **Centrale solaire** qui coûte 3 000$ pour la construction
  - Production : 300 kW de base
  - Coût d'exploitation : 15$/cycle
  - Avantage : Coût d'exploitation très faible
  - Inconvénient : Production moyenne

- **Centrale éolienne** qui coûte 4 000$ pour la construction
  - Production : 400 kW de base
  - Coût d'exploitation : 35$/cycle
  - Avantage : Bon compromis
  - Inconvénient : Production moyenne

**Comment faire :**
- Cliquez sur le bouton correspondant dans le panneau de contrôle
- Si vous n'avez pas assez d'argent, un dialogue d'erreur détaillé s'affiche avec :
  - Le coût requis
  - Vos fonds disponibles
  - Le manquant
  - Des conseils pour gagner de l'argent

### 2. **Amélioration de Centrales**
Pour améliorer une centrale existante vous pouvez cliquer sur une centrale existante, un dialogue s'affiche montrant le :
  - Niveau actuel et production
  - Coût d'amélioration
  - Nouvelle production (1.5 fois la production actuelle)
  - Niveau maximum : 5

**Formule d'amélioration :**
- Production : baseProduction × 1.5^(niveau-1)
- Coût : baseCost × 1.3^(niveau-1)

### 3. **Vente d'Électricité aux Résidences**
- Cliquez sur le bouton "⚡" d'une résidence rouge qui indique les résidence non satisfaites
- Le système vérifie :
  - Si la résidence n'est pas déjà satisfaite
  - Si vous avez assez de puissance disponible
- Si oui :
  - Vous gagnez l'argent (selon le pouvoir d'achat de la résidence)
  - La résidence devient verte (satisfaite)
  - Son bonheur passe à 100%

### 4. **Contrôle du Temps**
- **Pause/Reprendre** : Arrête ou reprend le temps automatique
- **Réinitialiser** : Redémarre une nouvelle partie
  - Votre confirmation es requise
  - Réinitialise argent, centrales, résidences

## C - Lecture de l'Interface

### 1 - Panneau d'Informations (À droite)
- **Argent disponible** : Vos ressources actuelles
- **Production totale** : Énergie produite par toutes vos centrales actives
- **Demande totale** : Énergie demandée par toutes les résidences
- **Ratio production/demande** : Indicateur de votre capacité
- **Bonheur global** : Moyenne du bonheur de toutes les résidences
- **Cycle actuel** : Numéro du cycle en cours (soit le nombre de semaine écoulés)

### 2 - Codes Couleurs
- **Résidences :**
  - 🟢 Vert : Électricité fournie, satisfaite
  - 🔴 Rouge : Pas d'électricité, insatisfaite
  
- **Centrales :**
  - ⚫ Gris foncé : Charbon
  - 🟡 Jaune : Solaire
  - 🔵 Bleu clair : Éolien
  - 🌫️ Grisé : Centrale inactive (fonds insuffisants)

## D - Mécaniques Importantes

### 1 - Système Économique

#### Gains d'Argent
Pour gagner de l'argent vous devez Vendre de l'électricité aux résidences. L'argent que vous allez ganger depend du pouvoir d'achat de la résidence suivant les contraintes suivantes:
  - Petite maison : 20-40$
  - Appartement : 50-80$
  - Gratte-ciel : 100-150$

#### Dépenses
Vous pouvez dépenser votre argent en améliorant votre réseaux électrique suivant les contraintes suivantes:
- **Construction de centrales** : Paiement unique
- **Amélioration de centrales** : Paiement unique
- **Coûts d'exploitation** : À chaque cycle, pour chaque centrale active
- **Coûts de maintenance**: À chaque cycle, pour chaque centrale active
Les coûts d'exploitation de maintenance dépendent du type et du niveau de la centrale.

### 2 - Gestion Automatique des Centrales

**Si vous n'avez pas assez d'argent pour payer les coûts d'exploitation et de maintenances :**

1. Le système calcule le déficit budgétaire
2. Il arrête automatiquement les centrales les plus coûteuses
3. Un dialogue informatif s'affiche montrant :
   - Les centrales arrêtées
   - L'impact sur les résidences non satisfaites
   - Des conseils pour récupérer
4. Les centrales arrêtées deviennent grisées
5. L'électricité est redistribuée aux résidences selon les priorités

**Redémarrage automatique :**
- Lorsque vous gagnez de l'argent, le système vérifie si vous pouvez redémarrer des centrales et les centrales redémarrent. automatiquement si possible

### 3 - Système de Bonheur

#### a - Calcul du Bonheur par Résidence
Au début du jeu tout les résident ont un niveau de bonheur à 1 c'est à dire à 100%. À chaque cycle passé sans électricité le niveau de bonheur d'une résidence décroît de 40% jusqu'a atteindre 0%.

#### b - Bonheur Global
Le bonheur globale est les moyenne des bonheurs individuelles de chaque résidences. **Le jeu est arrêté si le bonheur globale descent en base de 20%**

#### 4 - Dialogue de Fin de Partie
Quand le bonheur global tombe sous 20% :
- Le jeu se termine
- On affiche :
  - Cycle final atteint
  - Argent final
  - Option de recommencer

### 4 - Évolution de la Ville
Le système fait évoluer la ville de manière automatique sous les contraintes suivantes:

**Nouvelles résidences :**
- Apparaissent automatiquement tous les **3 cycles**
- Probabilité : **70%** à chaque opportunité
- Nombre : **1 à 3** résidences aléatoires
- Niveau : Aléatoire (Petite maison / Appartement / Gratte-ciel)

**Valeurs aléatoires :**
- Demande énergétique : Dans un intervalle selon le niveau
- Pouvoir d'achat : Dans un intervalle selon le niveau
- Garantit que chaque partie est différente

**Nous simulons aussi des événements aléatoire dans la ville suivant ces contraintes**:
- Une résidence deja fourni peux revenir en pénurie d'énergie et être marqué comme non satisfaite (maximum de 4 résidences par cycle)
- Les gains aléatoire peuvent s'ajouter à des cycle aléatoire pour simuler les subvention de l'état
- Et des dépense aléatoires peuvent subvenir pour simuler des taxes.

## E - Comportement spéciaux du jeu

### 1 - Reset du Jeu
Quand le joueur réinitialise ou recommence après game over :
- Nouvelle instance de la ville est créée
- Tous les composants visuels sont recréés

### 2 - Pause du Jeu
- Les dialogues mettent automatiquement le jeu en pause
- Reprise automatique après fermeture du dialogue
- Préservation du cycle du jeu

### 3 - Tooltips
- Survoler une centrale : Informations complètes
- Survoler une résidence : État énergétique et bonheur
- Survoler un Boutons : Description de l'action

# V - Ce que vous ne pouvez pas faire

### A - Limitations Permanentes
2. **Construire des résidences** : Elles apparaissent automatiquement et sont gérer par le jeu
4. **Vendre de l'électricité à une résidence déjà satisfaite**
5. **Construire sans argent**

### B  - Actions Impossibles Selon le Contexte
1. **Améliorer une centrale qui est deja au niveau maximum** : Message informatif affiché
2. **Vendre de l'électricité sans puissance disponible** : Dialogue d'avertissement
3. **Construire avec fonds insuffisants** : Dialogue d'erreur détaillé