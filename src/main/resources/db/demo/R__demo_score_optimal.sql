-- Jeu de démonstration de F4 v0.2.0, chargé avec le profil « demo ».
-- Enquête 2 « Le serveur de notes piraté » : 4 x 4 x 4 = 64 scénarios, 8 indices.
-- Les 8 indices laissent UN seul scénario (Dr. Moreau, Salle serveur, Ordinateur portable)
-- et le meilleur score possible est 4 (indices 10, 11, 12 et 13).
-- Migration répétable et idempotente : chaque ligne n'est insérée que si son id est absent.

INSERT INTO joueur_enquete (id, titre)
SELECT v.id, v.titre
FROM (VALUES (2, 'Le serveur de notes piraté')) AS v(id, titre)
WHERE NOT EXISTS (SELECT 1 FROM joueur_enquete e WHERE e.id = v.id);

INSERT INTO joueur_variable (id, enquete_id, code, ordre)
SELECT v.id, v.enquete_id, v.code, v.ordre
FROM (VALUES
    (4, 2, 'SUSPECT', 0),
    (5, 2, 'LIEU',    1),
    (6, 2, 'OBJET',   2)
) AS v(id, enquete_id, code, ordre)
WHERE NOT EXISTS (SELECT 1 FROM joueur_variable x WHERE x.id = v.id);

INSERT INTO joueur_valeur_domaine (id, variable_id, code, ordre)
SELECT v.id, v.variable_id, v.code, v.ordre
FROM (VALUES
    (41, 4, 'Mme Duval',           0),
    (42, 4, 'Dr. Moreau',          1),
    (43, 4, 'M. Garnier',          2),
    (44, 4, 'Mlle Petit',          3),
    (51, 5, 'Salle serveur',       0),
    (52, 5, 'Bibliothèque',        1),
    (53, 5, 'Reprographie',        2),
    (54, 5, 'Amphi B',             3),
    (61, 6, 'Clé USB',             0),
    (62, 6, 'Ordinateur portable', 1),
    (63, 6, 'Badge d''accès',      2),
    (64, 6, 'Câble réseau',        3)
) AS v(id, variable_id, code, ordre)
WHERE NOT EXISTS (SELECT 1 FROM joueur_valeur_domaine x WHERE x.id = v.id);

INSERT INTO joueur_indice (id, enquete_id, libelle)
SELECT v.id, v.enquete_id, v.libelle
FROM (VALUES
    (6,  2, 'Le coupable n''est pas Mme Duval'),
    (7,  2, 'Le coupable est Dr. Moreau ou Mme Duval'),
    (8,  2, 'L''incident a eu lieu en Salle serveur ou à la Reprographie'),
    (9,  2, 'Si le coupable est Dr. Moreau, le lieu n''est pas la Reprographie'),
    (10, 2, 'L''objet est l''Ordinateur portable ou le Badge d''accès'),
    (11, 2, 'Si l''incident a eu lieu en Salle serveur, l''objet n''est pas le Badge d''accès'),
    (12, 2, 'L''incident a eu lieu en Salle serveur, ou l''objet est la Clé USB'),
    (13, 2, 'Si l''incident a eu lieu en Salle serveur, le coupable est Dr. Moreau')
) AS v(id, enquete_id, libelle)
WHERE NOT EXISTS (SELECT 1 FROM joueur_indice x WHERE x.id = v.id);

-- Littéraux : (id, indice, variable, valeur, positif)
INSERT INTO joueur_litteral (id, indice_id, variable_id, valeur_id, positif)
SELECT v.id, v.indice_id, v.variable_id, v.valeur_id, v.positif
FROM (VALUES
    (21, 6,  4, 41, FALSE),
    (22, 7,  4, 42, TRUE),
    (23, 7,  4, 41, TRUE),
    (24, 8,  5, 51, TRUE),
    (25, 8,  5, 53, TRUE),
    (26, 9,  4, 42, FALSE),
    (27, 9,  5, 53, FALSE),
    (28, 10, 6, 62, TRUE),
    (29, 10, 6, 63, TRUE),
    (30, 11, 5, 51, FALSE),
    (31, 11, 6, 63, FALSE),
    (32, 12, 5, 51, TRUE),
    (33, 12, 6, 61, TRUE),
    (34, 13, 5, 51, FALSE),
    (35, 13, 4, 42, TRUE)
) AS v(id, indice_id, variable_id, valeur_id, positif)
WHERE NOT EXISTS (SELECT 1 FROM joueur_litteral x WHERE x.id = v.id);
