
package fr.miage.cluedo.generation.adapter.in.web;

import fr.miage.cluedo.generation.application.port.in.GenererEnqueteUseCase;
import fr.miage.cluedo.generation.application.port.in.GenererEnqueteDuJourUseCase;
import fr.miage.cluedo.generation.application.port.out.EnqueteRepository;
import fr.miage.cluedo.generation.domain.*;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api/v1/enquetes")
public class GenerationController {

    private final GenererEnqueteUseCase service;
    private final EnqueteRepository repository;
    private final GenererEnqueteDuJourUseCase serviceDuJour;

    public GenerationController(
            GenererEnqueteUseCase service,
            EnqueteRepository repository,
            GenererEnqueteDuJourUseCase serviceDuJour) {

        this.service = service;
        this.repository = repository;
        this.serviceDuJour = serviceDuJour;
    }

    @PostMapping
    public ResponseEntity<EnqueteResponse> generer(
            @RequestBody GenerationRequest request) {

        long seed = request.seed() != null
                ? request.seed()
                : ThreadLocalRandom.current().nextLong();

        Enquete enquete = service.generer(
                CatalogueEnquete.suspects(),
                CatalogueEnquete.lieux(),
                CatalogueEnquete.horaires(),
                CatalogueEnquete.moyensAcces(),
                seed);

        return ResponseEntity
                .created(URI.create(
                        "/api/v1/enquetes/" + enquete.id()))
                .body(EnqueteResponse.depuis(enquete));
    }

    @GetMapping("/du-jour")
    public ResponseEntity<EnqueteResponse> consulterDuJour() {

        Enquete enquete =
                serviceDuJour.obtenirEnqueteDuJour();

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(EnqueteResponse.depuis(enquete));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnqueteResponse> consulter(
            @PathVariable UUID id) {

        return repository.trouverParId(id)
                .map(EnqueteResponse::depuis)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }
}
