# Gestion d'une supérette

Mini-projet de Génie logiciel(S5): application desktop de gestion d'une supérette (produits, stocks, ventes, approvisionnements), réalisée en Java.

## Technologies

- Java (JDK 17 ou plus)
- Java Swing (interfaces graphiques)
- MySQL 8 (base de données)
- JDBC (MySQL Connector/J)
- NetBeans (IDE)

## Architecture trois tiers

```
  Présentation (Swing)  →  Métier (Services)  →  Données (DAO + JDBC)  →  MySQL
```
|Package | Rôle |
|---|---|
| Présentation | Fenêtres et formulaires Swing |
| Métier| Règles de gestion, transactions |
| Dao| Requêtes SQL avec JDBC |
| Modèle | Classes entités (Produit, Vente...) |
| Util | Connexion à la base, outils |

## Structure du projet

```
src/superette/
 ├─ modele/
     ├─ ApprovisionnementFrame.java
     ├─ Caissier.java
     ├─ Categorie.java
     ├─ Fournisseur.java
     ├─ LigneVente.java
     ├─ Produit.java
     └─Vente.java
 ├─ dao/
     ├─ ApprovisionnementDao.java
     ├─ CaissierDao.java
     ├─ CategorieDao.java
     ├─ FournisseurDao.java
     ├─ ProduitDao.java
     └─VenteDao.java
      
 ├─ présentation
     ├─ApprovisionnementFrame.java
     ├─CaissierFrame.java
     ├─CategorieFrame.java
     ├─ConnexionFrame.java
     ├─EtatsFrame.java
     ├─FournisseurFram.javae
     ├─Main.java
     ├─ProduitFrame.java
     ├─TableauBordFrame.java
     └─VenteFrame.java
 ├─ metier/
      ├─ApprovisionnementService.java
      ├─CaissierService.java
      ├─CategorieService.java
      ├─FournisseurService.java
      ├─ProduitService.java
      └─VenteService.java
      
 └─ util/
         ├─theme.java
         └─ ConnexionBD.java
```

## Fonctionnalités prévues

- Connexion à l'application (rôles ADMIN et CAISSIER)
- Tableau de bord
- Gestion des catégories, fournisseurs, produits et caissiers
- Gestion des ventes et des lignes de vente
- Gestion des approvisionnements
- Alerte sur les produits sous le seuil de stock
- Total des ventes d'une journée
- Détail et montant total d'une vente

## Règles de gestion

- Une vente diminue automatiquement le stock.
- Une vente est refusée si le stock est insuffisant.
- Un approvisionnement augmente automatiquement le stock.
- La quantité reçue lors d'un approvisionnement doit être strictement positive.
- Les ventes utilisent des transactions SQL (commit / rollback).

## Installation

1. Installer le JDK, NetBeans et MySQL (ou XAMPP).
2. Créer la base de données en exécutant le script `sql/superette.sql`.
3. Ouvrir le projet dans NetBeans.
4. Ajouter le driver `mysql-connector-j` dans **Libraries**.
5. Dans `ConnexionBD.java`, adapter l'utilisateur et le mot de passe MySQL si besoin.
6. Lancer `Main.java` (clic droit → Run File).

## Avancement

- [x] Conception (architecture, UML, modèle relationnel)
- [x] Base de données MySQL
- [x] Connexion JDBC (`ConnexionBD`)
- [ ] Classes model et exceptions
- [ ] DAO
- [ ] Services
- [ ] Interfaces Swing
- [ ] Ventes et approvisionnements
- [ ] Tableau de bord

## Auteur

Projet réalisé dans le cadre d'une formation en informatique L3.
