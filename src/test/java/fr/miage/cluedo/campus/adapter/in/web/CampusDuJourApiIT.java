package fr.miage.cluedo.campus.adapter.in.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

/** Le campus est généré, donc aucune donnée à insérer en base pour ces tests. */
@SpringBootTest
@AutoConfigureMockMvc
class CampusDuJourApiIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void campusFacile_repond200_avec6Batiments() throws Exception {
        mockMvc.perform(get("/api/v1/campus/du-jour")
                        .param("niveau", "FACILE")
                        .param("date", "2026-12-11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.batiments.length()").value(6))
                .andExpect(jsonPath("$.connexions.length()").value(16));
    }

    @Test
    void niveauInconnu_repond400() throws Exception {
        mockMvc.perform(get("/api/v1/campus/du-jour")
                        .param("niveau", "TRES_DUR"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void batimentInconnu_repond404() throws Exception {
        mockMvc.perform(get("/api/v1/campus/du-jour/trajets/verification")
                        .param("niveau", "FACILE")
                        .param("date", "2026-12-11")
                        .param("depart", "B01")
                        .param("arrivee", "B99")
                        .param("duree", "10"))
                .andExpect(status().isNotFound());
    }

    @Test
    void trajetMemeLieu_estPossible() throws Exception {
        mockMvc.perform(get("/api/v1/campus/du-jour/trajets/verification")
                        .param("niveau", "FACILE")
                        .param("date", "2026-12-11")
                        .param("depart", "B01")
                        .param("arrivee", "B01")
                        .param("duree", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.possible").value(true));
    }
}
