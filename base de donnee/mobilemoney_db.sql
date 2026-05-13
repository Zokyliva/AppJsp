-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : mer. 13 mai 2026 à 15:08
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `mobilemoney_db`
--

-- --------------------------------------------------------

--
-- Structure de la table `client`
--

CREATE TABLE `client` (
  `numtel` varchar(20) NOT NULL,
  `nom` varchar(100) NOT NULL,
  `sexe` enum('M','F') NOT NULL,
  `age` int(11) DEFAULT NULL CHECK (`age` >= 0 and `age` <= 150),
  `solde` int(11) DEFAULT 0 CHECK (`solde` >= 0),
  `mail` varchar(100) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `client`
--

INSERT INTO `client` (`numtel`, `nom`, `sexe`, `age`, `solde`, `mail`, `created_at`, `updated_at`) VALUES
('0341234567', 'RAKOTO Bernard', 'M', 40, 276400, 'bernard.rakoto@email.com', '2026-05-08 03:09:59', '2026-05-12 11:37:09'),
('0341234568', 'RASOARIMALALA Marie', 'F', 35, 762400, 'marie.rasoa@email.com', '2026-05-08 03:09:59', '2026-05-12 11:05:36'),
('0341234570', 'RAKOTOMALALA Faniry', 'F', 42, 448700, 'faniry.rakoto@email.com', '2026-05-08 03:09:59', '2026-05-12 13:29:56'),
('0378563252', 'kkkkkkkk', 'F', 18, 204000, 'zokyliva4@gmail.com', '2026-05-12 12:55:12', '2026-05-13 08:15:58'),
('0387632605', 'Heriniaina  RAZAFIMAMONJY', 'M', 23, 114500, 'zokyliva3@gmail.com', '2026-05-12 11:24:03', '2026-05-13 08:15:58');

-- --------------------------------------------------------

--
-- Structure de la table `envoi`
--

CREATE TABLE `envoi` (
  `idEnv` varchar(36) NOT NULL,
  `numEnvoyeur` varchar(20) NOT NULL,
  `numRecepteur` varchar(20) NOT NULL,
  `montant` int(11) NOT NULL CHECK (`montant` > 0),
  `date_envoi` timestamp NOT NULL DEFAULT current_timestamp(),
  `payer_frais_retrait` tinyint(1) DEFAULT 0,
  `raison` varchar(255) DEFAULT NULL,
  `frais_env_applied` int(11) DEFAULT 0,
  `frais_retrait_applied` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `envoi`
--

INSERT INTO `envoi` (`idEnv`, `numEnvoyeur`, `numRecepteur`, `montant`, `date_envoi`, `payer_frais_retrait`, `raison`, `frais_env_applied`, `frais_retrait_applied`) VALUES
('1527339c-e81b-4cff-bfd1-a8fbe7cdfe91', '0387632605', '0341234567', 50000, '2026-05-12 11:37:09', 1, 'hjjjkh', 500, 300),
('9a0ac5d9-8628-439d-92db-c5419d5a352d', '0387632605', '0378563252', 19500, '2026-05-12 12:55:39', 1, 'io ary eh', 500, 300),
('bfd5c8e4-08af-46ec-a88e-91cbb453a26d', '0387632605', '0378563252', 5000, '2026-05-12 14:24:39', 1, 'Io leka ah', 500, 300),
('d257033e-82a3-4341-8170-6221dcd1efcb', '0378563252', '0387632605', 20000, '2026-05-13 08:15:58', 0, 'Vola frais', 500, 300);

-- --------------------------------------------------------

--
-- Structure de la table `frais_envoi`
--

CREATE TABLE `frais_envoi` (
  `idEnv` varchar(10) NOT NULL,
  `montant1` int(11) NOT NULL,
  `montant2` int(11) NOT NULL,
  `frais_env` int(11) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `frais_envoi`
--

INSERT INTO `frais_envoi` (`idEnv`, `montant1`, `montant2`, `frais_env`, `created_at`) VALUES
('E001', 5, 50000, 500, '2026-05-08 03:09:57'),
('E002', 50001, 100000, 1000, '2026-05-08 03:09:57'),
('E003', 100001, 500000, 2000, '2026-05-08 03:09:57'),
('E004', 500001, 1000000, 4000, '2026-05-08 03:09:57');

-- --------------------------------------------------------

--
-- Structure de la table `frais_recep`
--

CREATE TABLE `frais_recep` (
  `idRec` varchar(10) NOT NULL,
  `montant1` int(11) NOT NULL,
  `montant2` int(11) NOT NULL,
  `frais_rec` int(11) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `frais_recep`
--

INSERT INTO `frais_recep` (`idRec`, `montant1`, `montant2`, `frais_rec`, `created_at`) VALUES
('R001', 5, 50000, 300, '2026-05-08 03:09:59'),
('R002', 50001, 100000, 600, '2026-05-08 03:09:59'),
('R003', 100001, 500000, 1200, '2026-05-08 03:09:59'),
('R004', 500001, 1000000, 2500, '2026-05-08 03:09:59'),
('R005', 1000001, 999999999, 5000, '2026-05-08 03:09:59');

-- --------------------------------------------------------

--
-- Structure de la table `retrait`
--

CREATE TABLE `retrait` (
  `idRet` varchar(36) NOT NULL,
  `numtel` varchar(20) NOT NULL,
  `montant` int(11) NOT NULL CHECK (`montant` > 0),
  `date_retrait` timestamp NOT NULL DEFAULT current_timestamp(),
  `idEnv` varchar(36) DEFAULT NULL,
  `frais_retrait_paye` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `retrait`
--

INSERT INTO `retrait` (`idRet`, `numtel`, `montant`, `date_retrait`, `idEnv`, `frais_retrait_paye`) VALUES
('3219f0f9-a0e2-4abd-a222-4c78572c2b00', '0341234570', 250000, '2026-05-12 13:29:56', NULL, 1200),
('5306ccd6-9328-4ee7-81f6-c8c82a6a85c7', '0387632605', 8000, '2026-05-12 11:46:02', NULL, 300),
('608d7892-13dc-427b-8710-35e11246aee6', '0341234570', 99000, '2026-05-12 12:21:43', NULL, 600);

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `client`
--
ALTER TABLE `client`
  ADD PRIMARY KEY (`numtel`),
  ADD UNIQUE KEY `mail` (`mail`);

--
-- Index pour la table `envoi`
--
ALTER TABLE `envoi`
  ADD PRIMARY KEY (`idEnv`),
  ADD KEY `idx_date_envoi` (`date_envoi`),
  ADD KEY `idx_envoyeur` (`numEnvoyeur`),
  ADD KEY `idx_recepteur` (`numRecepteur`);

--
-- Index pour la table `frais_envoi`
--
ALTER TABLE `frais_envoi`
  ADD PRIMARY KEY (`idEnv`);

--
-- Index pour la table `frais_recep`
--
ALTER TABLE `frais_recep`
  ADD PRIMARY KEY (`idRec`);

--
-- Index pour la table `retrait`
--
ALTER TABLE `retrait`
  ADD PRIMARY KEY (`idRet`),
  ADD KEY `numtel` (`numtel`),
  ADD KEY `idEnv` (`idEnv`),
  ADD KEY `idx_date_retrait` (`date_retrait`);

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `envoi`
--
ALTER TABLE `envoi`
  ADD CONSTRAINT `envoi_ibfk_1` FOREIGN KEY (`numEnvoyeur`) REFERENCES `client` (`numtel`),
  ADD CONSTRAINT `envoi_ibfk_2` FOREIGN KEY (`numRecepteur`) REFERENCES `client` (`numtel`);

--
-- Contraintes pour la table `retrait`
--
ALTER TABLE `retrait`
  ADD CONSTRAINT `retrait_ibfk_1` FOREIGN KEY (`numtel`) REFERENCES `client` (`numtel`),
  ADD CONSTRAINT `retrait_ibfk_2` FOREIGN KEY (`idEnv`) REFERENCES `envoi` (`idEnv`) ON DELETE SET NULL;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
