-- F3 : campus de démonstration (chargé uniquement avec le profil « demo »).
-- Idempotent : relancer l'application ne crée aucun doublon.

-- BÂTIMENTS
INSERT INTO batiment (code, nom) SELECT 'ALLAIS', 'Bâtiment Maurice Allais' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'ALLAIS');
INSERT INTO batiment (code, nom) SELECT 'VEIL', 'Bâtiment Simone Veil' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'VEIL');
INSERT INTO batiment (code, nom) SELECT 'BU', 'Bibliothèque universitaire' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'BU');
INSERT INTO batiment (code, nom) SELECT 'RIC', 'Bâtiment Paul Ricœur' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'RIC');
INSERT INTO batiment (code, nom) SELECT 'GRAP', 'Bâtiment Pierre Grappin' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'GRAP');
INSERT INTO batiment (code, nom) SELECT 'RAM', 'Bâtiment Clémence Ramnoux' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'RAM');
INSERT INTO batiment (code, nom) SELECT 'MDE', 'Maison de l''Étudiant' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'MDE');
INSERT INTO batiment (code, nom) SELECT 'RU', 'Restaurant universitaire CROUS' WHERE NOT EXISTS (SELECT 1 FROM batiment WHERE code = 'RU');

-- CONNEXIONS (une ligne par sens)
-- ALLAIS <-> VEIL (3 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'ALLAIS', 'VEIL', 3 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'ALLAIS' AND arrivee = 'VEIL');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'VEIL', 'ALLAIS', 3 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'VEIL' AND arrivee = 'ALLAIS');
-- ALLAIS <-> BU (12 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'ALLAIS', 'BU', 12 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'ALLAIS' AND arrivee = 'BU');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'BU', 'ALLAIS', 12 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'BU' AND arrivee = 'ALLAIS');
-- ALLAIS <-> MDE (7 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'ALLAIS', 'MDE', 7 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'ALLAIS' AND arrivee = 'MDE');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'MDE', 'ALLAIS', 7 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'MDE' AND arrivee = 'ALLAIS');
-- ALLAIS <-> GRAP (15 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'ALLAIS', 'GRAP', 15 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'ALLAIS' AND arrivee = 'GRAP');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'GRAP', 'ALLAIS', 15 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'GRAP' AND arrivee = 'ALLAIS');
-- VEIL <-> MDE (5 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'VEIL', 'MDE', 5 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'VEIL' AND arrivee = 'MDE');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'MDE', 'VEIL', 5 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'MDE' AND arrivee = 'VEIL');
-- VEIL <-> RAM (15 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'VEIL', 'RAM', 15 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'VEIL' AND arrivee = 'RAM');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RAM', 'VEIL', 15 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RAM' AND arrivee = 'VEIL');
-- BU <-> RIC (8 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'BU', 'RIC', 8 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'BU' AND arrivee = 'RIC');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RIC', 'BU', 8 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RIC' AND arrivee = 'BU');
-- BU <-> RU (4 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'BU', 'RU', 4 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'BU' AND arrivee = 'RU');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RU', 'BU', 4 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RU' AND arrivee = 'BU');
-- RU <-> RIC (2 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RU', 'RIC', 2 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RU' AND arrivee = 'RIC');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RIC', 'RU', 2 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RIC' AND arrivee = 'RU');
-- RIC <-> GRAP (6 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RIC', 'GRAP', 6 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RIC' AND arrivee = 'GRAP');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'GRAP', 'RIC', 6 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'GRAP' AND arrivee = 'RIC');
-- GRAP <-> RAM (4 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'GRAP', 'RAM', 4 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'GRAP' AND arrivee = 'RAM');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RAM', 'GRAP', 4 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RAM' AND arrivee = 'GRAP');
-- MDE <-> RAM (6 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'MDE', 'RAM', 6 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'MDE' AND arrivee = 'RAM');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RAM', 'MDE', 6 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RAM' AND arrivee = 'MDE');
-- RU <-> MDE (9 min)
INSERT INTO connexion (depart, arrivee, duree) SELECT 'RU', 'MDE', 9 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'RU' AND arrivee = 'MDE');
INSERT INTO connexion (depart, arrivee, duree) SELECT 'MDE', 'RU', 9 WHERE NOT EXISTS (SELECT 1 FROM connexion WHERE depart = 'MDE' AND arrivee = 'RU');