package fr.miage.cluedo.joueur.adapter.out.persistence;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

interface ScorePartieJpaRepository extends JpaRepository<ScorePartieJpa, Long> {

    List<ScorePartieJpa> findByEnqueteIdOrderByIdDesc(long enqueteId, Pageable page);

    Optional<ScorePartieJpa> findByIdAndEnqueteId(long id, long enqueteId);
}
