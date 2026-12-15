package fr.miage.cluedo.joueur.adapter.in.web;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

/** API des scores de bout en bout, sur la vraie migration V9 et l'enquête de démonstration 2. */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("demo")
@Transactional
@TestPropertySource(properties = "spring.datasource.url=jdbc:h2:mem:score_web_it;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DEFAULT_NULL_ORDERING=HIGH")
class ScoreApiIT {

    private static final String BONNE_ACCUSATION = """
            {"SUSPECT": "Dr. Moreau", "LIEU": "Salle serveur", "OBJET": "Ordinateur portable"}""";

    @Autowired
    private MockMvc mockMvc;

    private ResultActions soumettre(long enqueteId, String corps) throws Exception {
        return mockMvc.perform(post("/api/v1/joueur/enquetes/" + enqueteId + "/scores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(corps));
    }

    private static String corps(String indices, String accusation) {
        return "{\"pseudoJoueur\": \"Nathan\", \"indicesUtilisesIds\": " + indices
                + ", \"hypotheseFinale\": " + accusation + "}";
    }

    @Test
    void post_renvoie_201_location_et_le_meilleur_score_4() throws Exception {
        soumettre(2, corps("[10, 11, 12, 13]", BONNE_ACCUSATION))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern("/api/v1/joueur/enquetes/2/scores/\\d+")))
                .andExpect(jsonPath("$.resolu", is(true)))
                .andExpect(jsonPath("$.coupDeChance", is(false)))
                .andExpect(jsonPath("$.meilleurScorePossible", is(4)))
                .andExpect(jsonPath("$.ecart", is(0)))
                .andExpect(jsonPath("$.scorePoints", is(100)))
                .andExpect(jsonPath("$.indicesOptimauxIds", contains(10, 11, 12, 13)))
                .andExpect(jsonPath("$.etatsExploresBfs", is(163)));
    }

    @Test
    void la_location_et_l_historique_restituent_la_partie() throws Exception {
        String emplacement = soumettre(2, corps("[6, 7, 8, 9, 10, 11, 12, 13]", BONNE_ACCUSATION))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");

        mockMvc.perform(get(emplacement))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scorePoints", is(40)));
        mockMvc.perform(get("/api/v1/joueur/enquetes/2/scores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].pseudoJoueur", is("Nathan")))
                .andExpect(jsonPath("$[0].ecart", is(4)));
    }

    @Test
    void accusation_fausse_201_avec_ecart_null() throws Exception {
        soumettre(2, corps("[10]", """
                {"SUSPECT": "M. Garnier", "LIEU": "Amphi B", "OBJET": "Câble réseau"}"""))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.resolu", is(false)))
                .andExpect(jsonPath("$.ecart", nullValue()))
                .andExpect(jsonPath("$.scorePoints", is(0)));
    }

    @Test
    void erreurs_400_en_problem_json() throws Exception {
        // accusation incomplète
        soumettre(2, corps("[10]", "{\"SUSPECT\": \"Dr. Moreau\"}")).andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));
        // indice inconnu
        soumettre(2, corps("[999]", BONNE_ACCUSATION)).andExpect(status().isBadRequest());
        // pseudo vide, puis champs absents
        soumettre(2, "{\"pseudoJoueur\": \" \", \"indicesUtilisesIds\": [], \"hypotheseFinale\": {}}")
                .andExpect(status().isBadRequest());
        soumettre(2, "{}").andExpect(status().isBadRequest());
        // enquête 1 : ses 5 indices laissent 18 scénarios
        soumettre(1, corps("[1]", """
                {"SUSPECT": "Mme Duval", "LIEU": "Salle serveur", "OBJET": "Clé USB"}"""))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));
        // pagination hors bornes
        mockMvc.perform(get("/api/v1/joueur/enquetes/2/scores?taille=1000")).andExpect(status().isBadRequest());
    }

    @Test
    void erreurs_404() throws Exception {
        soumettre(999, corps("[]", BONNE_ACCUSATION)).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/v1/joueur/enquetes/999/scores")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/v1/joueur/enquetes/2/scores/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title", is("Score introuvable")));
    }

    @Test
    void openapi_expose_les_endpoints_de_score() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(jsonPath("$.paths", hasKey("/api/v1/joueur/enquetes/{id}/scores")))
                .andExpect(jsonPath("$.paths", hasKey("/api/v1/joueur/enquetes/{id}/scores/{scoreId}")));
    }
}
