USE stages_alternance;

INSERT INTO utilisateurs (username, password, role, actif) VALUES
('responsable', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'RESPONSABLE_STAGES', TRUE),
('entreprise1', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ENTREPRISE', TRUE),
('etudiant1',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ETUDIANT', TRUE),
('etudiant2',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ETUDIANT', TRUE),
('encadreur1',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ENCADREUR', TRUE);

INSERT INTO entreprises (utilisateur_id, nom, secteur_activite, adresse, contact_email, telephone) VALUES
((SELECT id FROM utilisateurs WHERE username = 'entreprise1'), 'GabonTech Solutions', 'Informatique & Numérique', 'Boulevard Triomphal, Libreville', 'rh@gabontech.ga', '+241 01 44 55 66');

INSERT INTO etudiants (utilisateur_id, matricule, nom, prenom, email, telephone, filiere, niveau) VALUES
((SELECT id FROM utilisateurs WHERE username = 'etudiant1'), 'INPTIC-2026-001', 'Ndong', 'Kevin', 'kevin.ndong@etudiant.ga', '+241 06 11 22 33', 'Génie Informatique', 'Licence 2'),
((SELECT id FROM utilisateurs WHERE username = 'etudiant2'), 'INPTIC-2026-002', 'Mba', 'Chloe', 'chloe.mba@etudiant.ga', '+241 07 88 99 00', 'Génie Informatique', 'Licence 2');

INSERT INTO encadreurs (utilisateur_id, nom, prenom, email, departement) VALUES
((SELECT id FROM utilisateurs WHERE username = 'encadreur1'), 'Obiang', 'Paul', 'paul.obiang@inptic.ga', 'Département Informatique');

INSERT INTO offres (entreprise_id, titre, description, domaine, duree_semaines, date_publication, date_expiration, statut) VALUES
((SELECT id FROM entreprises WHERE nom = 'GabonTech Solutions'), 'Développeur Web Junior (Alternance)', 'Participation au développement d''applications web métier.', 'Développement Web', 12, '2026-11-01', '2026-12-31', 'OUVERTE'),
((SELECT id FROM entreprises WHERE nom = 'GabonTech Solutions'), 'Assistant Administration Réseau & Sécurité', 'Support réseau local et supervision de postes.', 'Réseaux & Sécurité', 8, '2026-10-01', '2026-10-31', 'EXPIREE');

INSERT INTO candidatures (offre_id, etudiant_id, cv_nom_fichier, cv_chemin, message_motivation, statut) VALUES
((SELECT id FROM offres WHERE titre = 'Développeur Web Junior (Alternance)'), (SELECT id FROM etudiants WHERE matricule = 'INPTIC-2026-001'), 'cv_kevin_ndong.pdf', 'uploads/cv_kevin_ndong.pdf', 'Motivé pour mettre en pratique mes compétences Java et web.', 'RETENUE'),
((SELECT id FROM offres WHERE titre = 'Développeur Web Junior (Alternance)'), (SELECT id FROM etudiants WHERE matricule = 'INPTIC-2026-002'), 'cv_chloe_mba.pdf', 'uploads/cv_chloe_mba.pdf', 'Intéressée par l''alternance en génie logiciel.', 'EN_ATTENTE');

INSERT INTO stages (candidature_id, etudiant_id, offre_id, encadreur_id, sujet, date_debut, date_fin, statut) VALUES
((SELECT id FROM candidatures WHERE etudiant_id = (SELECT id FROM etudiants WHERE matricule = 'INPTIC-2026-001')),
 (SELECT id FROM etudiants WHERE matricule = 'INPTIC-2026-001'),
 (SELECT id FROM offres WHERE titre = 'Développeur Web Junior (Alternance)'),
 (SELECT id FROM encadreurs WHERE email = 'paul.obiang@inptic.ga'),
 'Portail interne de suivi des demandes', '2026-11-02', '2027-01-24', 'EN_COURS');

INSERT INTO journaux_stage (stage_id, semaine_numero, date_debut_semaine, resume_activites, competences_acquises, difficultes) VALUES
((SELECT id FROM stages LIMIT 1), 1, '2026-11-02', 'Prise en main de l''environnement, analyse du cahier des charges et modélisation.', 'Git, analyse fonctionnelle', 'Prise en main des outils internes');

INSERT INTO journaux_actions (acteur, action, details) VALUES
('responsable', 'INITIALISATION_BDD', 'Chargement du jeu de données initial du Thème 4');
