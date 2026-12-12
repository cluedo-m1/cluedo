CREATE TABLE generation_enquete_du_jour (
    date_enquete DATE PRIMARY KEY,
    enquete_id UUID NOT NULL UNIQUE,

    CONSTRAINT fk_generation_enquete_du_jour
        FOREIGN KEY (enquete_id)
        REFERENCES generation_enquete(id)
);

CREATE TABLE generation_verrou_quotidien (
    id INTEGER PRIMARY KEY,
    CONSTRAINT ck_generation_verrou_quotidien
        CHECK (id = 1)
);

INSERT INTO generation_verrou_quotidien (id)
VALUES (1);