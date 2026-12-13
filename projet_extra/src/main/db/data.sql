-- Active: 1797011735033@@127.0.0.1@3306@sante

insert into sexe (libelle) values ('M'), ('F');
INSERT INTO patients (nom, prenom, dateDeNaissance, lieuDeNaissance, idSexe, nationalite, telephone, adresse)
VALUES 
    ('Rakoto', 'Jean-Baptiste', '1985-04-12', 'Antananarivo', (SELECT id FROM sexe WHERE libelle = 'M'), 'Malgache', '+261 34 12 345 67', 'Lot II M 45 Ter, Antananarivo 101'),
    ('Rasoamanana', 'Vololona', '1992-11-28', 'Toamasina', (SELECT id FROM sexe WHERE libelle = 'F'), 'Malgache', '+261 32 98 765 43', 'Boulevard Joffre, Toamasina 501'),
    ('Andrianasolo', 'Faly', '2001-07-03', 'Fianarantsoa', (SELECT id FROM sexe WHERE libelle = 'M'), 'Malgache', '+261 33 45 678 90', 'Rue du Général Leclerc, Fianarantsoa 301');


-- 1. Établissements médicaux
INSERT INTO etablissement (libelle) VALUES
('CHU Joseph Ravoahangy Andrianavalona'),
('Clinique Saint-Luc'),
('Centre Médical du Centre-Ville'),
('Polyclinique d\'Ankorondrano');

-- 2. Médecins
INSERT INTO medecins (nom, prenom, specialite, telephone, email, adresse) VALUES
('Rakoto', 'Hery', 'Médecine générale', '+261 34 12 345 67', 'h.rakoto@sante-exemple.mg', 'Lot IVB 12 Analakely'),
('Rajaonarison', 'Nantenaina', 'Cardiologie', '+261 33 98 765 43', 'n.rajaonarison@sante-exemple.mg', 'Rue Rainitovo Antsahavola'),
('Randria', 'Miora', 'Pédiatrie', '+261 32 55 443 21', 'm.randria@sante-exemple.mg', 'Route Circulaire Ankorondrano'),
('Andriamampianina', 'Tahina', 'Dermatologie', '+261 34 77 889 10', 't.andriamampianina@sante-exemple.mg', 'Avenue de l\'Indépendance');

-- 3. Médicaments (pour les lignes d'ordonnance)
INSERT INTO medicament (libelle) VALUES
('Paracétamol 500 mg'),
('Amoxicilline 500 mg'),
('Ibuprofène 400 mg'),
('Oméprazole 20 mg'),
('Amlodipine 5 mg'),
('Salbutamol 100 µg'),
('Cétirizine 10 mg'),
('Vitamine C 500 mg');