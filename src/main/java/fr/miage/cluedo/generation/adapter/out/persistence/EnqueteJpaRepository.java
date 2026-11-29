package fr.miage.cluedo.generation.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository("generationEnqueteJpaRepository")
public interface EnqueteJpaRepository
        extends JpaRepository<EnqueteEntity, UUID> {
}