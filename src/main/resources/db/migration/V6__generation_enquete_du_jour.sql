
CREATE TABLE generation_enquete_du_jour (
    date_enquete DATE PRIMARY KEY,
    enquete_id UUID NOT NULL UNIQUE,

    CONSTRAINT fk_generation_enquete_du_jour
        FOREIGN KEY (enquete_id)
        REFERENCES generation_enquete(id)
);
