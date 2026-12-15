
package fr.miage.cluedo.generation.adapter.out.persistence;

import fr.miage.cluedo.generation.application.port.out.EnqueteDuJourRepository;
import fr.miage.cluedo.generation.application.port.out.EnqueteRepository;
import fr.miage.cluedo.generation.domain.Enquete;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class EnqueteDuJourPersistenceAdapter
        implements EnqueteDuJourRepository {

    private final JdbcTemplate jdbc;
    private final EnqueteRepository repository;

    public EnqueteDuJourPersistenceAdapter(
            JdbcTemplate jdbc,
            EnqueteRepository repository
    ) {
        this.jdbc = jdbc;
        this.repository = repository;
    }





    @Override
@Transactional(propagation = Propagation.MANDATORY)
public void verrouillerGeneration() {

    jdbc.queryForObject("""
            SELECT id
            FROM generation_verrou_quotidien
            WHERE id = 1
            FOR UPDATE
            """,
            Integer.class
    );
}

    @Override
    @Transactional(readOnly = true)
    public Optional<Enquete> trouverParDate(LocalDate date) {

        List<UUID> ids = jdbc.query("""
                SELECT enquete_id
                FROM generation_enquete_du_jour
                WHERE date_enquete = ?
                """,
                (rs, n) -> rs.getObject(
                        "enquete_id", UUID.class),
                date
        );

        return ids.stream()
                .findFirst()
                .flatMap(repository::trouverParId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enquete> trouverHistorique(
            LocalDate dateDebut,
            LocalDate dateFin
    ) {
        List<UUID> ids = jdbc.query("""
                SELECT enquete_id
                FROM generation_enquete_du_jour
                WHERE date_enquete >= ?
                  AND date_enquete < ?
                ORDER BY date_enquete
                """,
                (rs, n) -> rs.getObject(
                        "enquete_id", UUID.class),
                dateDebut,
                dateFin
        );

        return ids.stream()
                .map(id -> repository.trouverParId(id)
                        .orElseThrow())
                .toList();
    }

    @Override
    @Transactional
    public void sauvegarder(
            LocalDate date,
            Enquete enquete
    ) {
        repository.sauvegarder(enquete);

        jdbc.update("""
                INSERT INTO generation_enquete_du_jour
                (date_enquete, enquete_id)
                VALUES (?, ?)
                """,
                date,
                enquete.id()
        );
    }
}
