CREATE DATABASE IF NOT EXISTS stages_alternance
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE stages_alternance;

CREATE TABLE utilisateurs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(30) NOT NULL,
    actif BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE entreprises (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    utilisateur_id BIGINT UNIQUE,
    nom VARCHAR(150) NOT NULL,
    secteur_activite VARCHAR(100) NOT NULL,
    adresse VARCHAR(255) NOT NULL,
    contact_email VARCHAR(150) NOT NULL,
    telephone VARCHAR(40) NOT NULL,
    CONSTRAINT fk_entreprise_utilisateur FOREIGN KEY (utilisateur_id) REFERENCES utilisateurs(id)
) ENGINE=InnoDB;

CREATE TABLE etudiants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    utilisateur_id BIGINT UNIQUE,
    matricule VARCHAR(50) NOT NULL UNIQUE,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    telephone VARCHAR(40),
    filiere VARCHAR(100) NOT NULL,
    niveau VARCHAR(50) NOT NULL,
    CONSTRAINT fk_etudiant_utilisateur FOREIGN KEY (utilisateur_id) REFERENCES utilisateurs(id)
) ENGINE=InnoDB;

CREATE TABLE encadreurs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    utilisateur_id BIGINT UNIQUE,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    departement VARCHAR(100) NOT NULL,
    CONSTRAINT fk_encadreur_utilisateur FOREIGN KEY (utilisateur_id) REFERENCES utilisateurs(id)
) ENGINE=InnoDB;

CREATE TABLE offres (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    entreprise_id BIGINT NOT NULL,
    titre VARCHAR(180) NOT NULL,
    description TEXT NOT NULL,
    domaine VARCHAR(100) NOT NULL,
    duree_semaines INT NOT NULL,
    date_publication DATE NOT NULL,
    date_expiration DATE NOT NULL,
    statut VARCHAR(30) NOT NULL DEFAULT 'OUVERTE',
    CONSTRAINT fk_offre_entreprise FOREIGN KEY (entreprise_id) REFERENCES entreprises(id)
) ENGINE=InnoDB;

CREATE TABLE candidatures (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    offre_id BIGINT NOT NULL,
    etudiant_id BIGINT NOT NULL,
    date_candidature DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cv_nom_fichier VARCHAR(255) NOT NULL,
    cv_chemin VARCHAR(500) NOT NULL,
    message_motivation TEXT,
    statut VARCHAR(30) NOT NULL DEFAULT 'EN_ATTENTE',
    CONSTRAINT fk_candidature_offre FOREIGN KEY (offre_id) REFERENCES offres(id),
    CONSTRAINT fk_candidature_etudiant FOREIGN KEY (etudiant_id) REFERENCES etudiants(id),
    CONSTRAINT uq_candidature_offre_etudiant UNIQUE (offre_id, etudiant_id)
) ENGINE=InnoDB;

CREATE TABLE stages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    candidature_id BIGINT NOT NULL UNIQUE,
    etudiant_id BIGINT NOT NULL,
    offre_id BIGINT NOT NULL,
    encadreur_id BIGINT,
    sujet VARCHAR(200) NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    statut VARCHAR(30) NOT NULL DEFAULT 'EN_COURS',
    CONSTRAINT fk_stage_candidature FOREIGN KEY (candidature_id) REFERENCES candidatures(id),
    CONSTRAINT fk_stage_etudiant FOREIGN KEY (etudiant_id) REFERENCES etudiants(id),
    CONSTRAINT fk_stage_offre FOREIGN KEY (offre_id) REFERENCES offres(id),
    CONSTRAINT fk_stage_encadreur FOREIGN KEY (encadreur_id) REFERENCES encadreurs(id)
) ENGINE=InnoDB;

CREATE TABLE journaux_stage (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    stage_id BIGINT NOT NULL,
    semaine_numero INT NOT NULL,
    date_debut_semaine DATE NOT NULL,
    resume_activites TEXT NOT NULL,
    competences_acquises TEXT,
    difficultes TEXT,
    date_saisie DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_journal_stage FOREIGN KEY (stage_id) REFERENCES stages(id),
    CONSTRAINT uq_journal_stage_semaine UNIQUE (stage_id, semaine_numero)
) ENGINE=InnoDB;

CREATE TABLE evaluations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    stage_id BIGINT NOT NULL,
    type_evaluateur VARCHAR(30) NOT NULL,
    note_technique DECIMAL(4,2) NOT NULL,
    note_comportement DECIMAL(4,2) NOT NULL,
    commentaire TEXT NOT NULL,
    date_evaluation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_evaluation_stage FOREIGN KEY (stage_id) REFERENCES stages(id),
    CONSTRAINT uq_evaluation_stage_type UNIQUE (stage_id, type_evaluateur)
) ENGINE=InnoDB;

CREATE TABLE journaux_actions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    acteur VARCHAR(120) NOT NULL,
    action VARCHAR(120) NOT NULL,
    details VARCHAR(500) NOT NULL,
    date_action DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;