-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le : mer. 23 déc. 2026 à 18:03
-- Version du serveur : 8.4.7
-- Version de PHP : 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `superette`
--

-- --------------------------------------------------------

--
-- Structure de la table `approvisionnement`
--

DROP TABLE IF EXISTS `approvisionnement`;
CREATE TABLE IF NOT EXISTS `approvisionnement` (
  `id_appro` int NOT NULL AUTO_INCREMENT,
  `date_appro` datetime NOT NULL,
  `quantite` int NOT NULL,
  `id_produit` int NOT NULL,
  PRIMARY KEY (`id_appro`),
  KEY `id_produit` (`id_produit`)
) ENGINE=MyISAM AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `approvisionnement`
--

INSERT INTO `approvisionnement` (`id_appro`, `date_appro`, `quantite`, `id_produit`) VALUES
(1, '2026-11-28 00:03:41', 10, 2),
(2, '2026-12-10 16:08:14', 80, 2),
(3, '2026-12-10 16:08:46', 60, 1),
(4, '2026-12-10 16:21:40', 20, 3),
(5, '2026-12-11 14:11:03', 12, 1),
(6, '2026-12-11 14:15:16', 12, 3);

-- --------------------------------------------------------

--
-- Structure de la table `caissier`
--

DROP TABLE IF EXISTS `caissier`;
CREATE TABLE IF NOT EXISTS `caissier` (
  `id_caissier` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `prenom` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `telephone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `mot_de_passe` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_caissier`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `caissier`
--

INSERT INTO `caissier` (`id_caissier`, `nom`, `prenom`, `telephone`, `email`, `mot_de_passe`) VALUES
(1, '', '', '', '', '');

-- --------------------------------------------------------

--
-- Structure de la table `categorie`
--

DROP TABLE IF EXISTS `categorie`;
CREATE TABLE IF NOT EXISTS `categorie` (
  `id_categorie` int NOT NULL AUTO_INCREMENT,
  `libelle` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`id_categorie`)
) ENGINE=MyISAM AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `categorie`
--

INSERT INTO `categorie` (`id_categorie`, `libelle`) VALUES
(1, 'Boissons'),
(2, 'Épicerie'),
(3, 'Boulangerie'),
(4, 'Fruits et légumes'),
(6, 'Cosmetique');

-- --------------------------------------------------------

--
-- Structure de la table `fournisseur`
--

DROP TABLE IF EXISTS `fournisseur`;
CREATE TABLE IF NOT EXISTS `fournisseur` (
  `id_fournisseur` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(80) COLLATE utf8mb4_unicode_ci NOT NULL,
  `telephone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `adresse` varchar(150) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_fournisseur`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `fournisseur`
--

INSERT INTO `fournisseur` (`id_fournisseur`, `nom`, `telephone`, `email`, `adresse`) VALUES
(1, '', '', '', '');

-- --------------------------------------------------------

--
-- Structure de la table `ligne_vente`
--

DROP TABLE IF EXISTS `ligne_vente`;
CREATE TABLE IF NOT EXISTS `ligne_vente` (
  `id_ligne` int NOT NULL AUTO_INCREMENT,
  `id_vente` int NOT NULL,
  `id_produit` int NOT NULL,
  `quantite` int NOT NULL,
  `prix_unitaire` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_ligne`),
  KEY `id_vente` (`id_vente`),
  KEY `id_produit` (`id_produit`)
) ENGINE=MyISAM AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `ligne_vente`
--

INSERT INTO `ligne_vente` (`id_ligne`, `id_vente`, `id_produit`, `quantite`, `prix_unitaire`) VALUES
(1, 1, 2, 3, 200.00),
(2, 2, 2, 2, 200.00),
(3, 3, 2, 8, 200.00),
(4, 3, 1, 4, 250.00),
(5, 4, 1, 3, 250.00),
(6, 5, 3, 2, 750.00),
(7, 6, 2, 2, 200.00),
(8, 6, 1, 1, 250.00),
(9, 7, 1, 2, 25.00),
(10, 7, 2, 4, 20.00),
(11, 8, 2, 50, 20.00),
(12, 9, 3, 16, 75.00),
(13, 10, 3, 10, 75.00),
(14, 11, 4, 6, 30.00),
(15, 12, 1, 2, 25.00),
(16, 12, 2, 4, 20.00),
(17, 13, 1, 80, 25.00);

-- --------------------------------------------------------

--
-- Structure de la table `produit`
--

DROP TABLE IF EXISTS `produit`;
CREATE TABLE IF NOT EXISTS `produit` (
  `id_produit` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `code_barres` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `prix_vente` decimal(10,2) NOT NULL,
  `quantite_stock` int NOT NULL DEFAULT '0',
  `seuil_alerte` int DEFAULT '10',
  `id_categorie` int NOT NULL,
  `id_fournisseur` int NOT NULL,
  PRIMARY KEY (`id_produit`),
  UNIQUE KEY `code_barres` (`code_barres`),
  KEY `id_categorie` (`id_categorie`),
  KEY `id_fournisseur` (`id_fournisseur`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `produit`
--

INSERT INTO `produit` (`id_produit`, `nom`, `code_barres`, `prix_vente`, `quantite_stock`, `seuil_alerte`, `id_categorie`, `id_fournisseur`) VALUES
(1, 'Lait', '33333333', 25.00, 10, 15, 1, 1),
(2, 'pain', '2222', 20.00, 97, 15, 1, 1),
(3, 'Izem', '111', 75.00, 16, 10, 1, 1),
(4, 'Bouglez', '444', 30.00, 18, 10, 1, 1);

-- --------------------------------------------------------

--
-- Structure de la table `vente`
--

DROP TABLE IF EXISTS `vente`;
CREATE TABLE IF NOT EXISTS `vente` (
  `id_vente` int NOT NULL AUTO_INCREMENT,
  `date_vente` datetime NOT NULL,
  `id_caissier` int NOT NULL,
  PRIMARY KEY (`id_vente`),
  KEY `id_caissier` (`id_caissier`)
) ENGINE=MyISAM AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `vente`
--

INSERT INTO `vente` (`id_vente`, `date_vente`, `id_caissier`) VALUES
(1, '2026-11-27 23:58:57', 1),
(2, '2026-11-27 23:59:41', 1),
(3, '2026-11-28 00:05:53', 1),
(4, '2026-11-28 00:18:55', 1),
(5, '2026-11-28 01:08:40', 1),
(6, '2026-12-10 16:07:49', 1),
(7, '2026-12-10 16:20:19', 1),
(8, '2026-12-10 16:30:11', 1),
(9, '2026-12-10 16:32:47', 1),
(10, '2026-12-10 16:32:57', 1),
(11, '2026-12-11 14:10:44', 1),
(12, '2026-12-13 11:04:26', 1),
(13, '2026-12-13 15:06:00', 1);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
