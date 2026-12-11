package fr.miage.cluedo.solveur.adapter.in.web;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class DifficulteControllerIT {

    @Autowired
    private MockMvc mockMvc;

    private static final String VARIABLES = """
            "variables": {
              "Coupable": ["Alice", "Bob", "Chloé"],
              "Lieu": ["salle", "imprimante", "serveur"]
            }
            """;

    @Test
    void devraitRepondre200AvecUneProfondeurDeTroisPourLeCasDeReference() throws Exception {
        String json = "{" + VARIABLES + """
                ,
                "indices": [
                  {"type": "EXCLUSION", "variable": "Lieu", "valeur": "salle"},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Alice",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Chloé",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Bob",
                   "variableY": "Lieu", "valeursAutoriseesY": ["imprimante"]}
                ]
                }
                """;

        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.profondeur").value(3))
                .andExpect(jsonPath("$.niveau").value("MOYENNE"))
                .andExpect(jsonPath("$.hypothesesNecessaires").value(false))
                .andExpect(jsonPath("$.etapes", hasSize(4)));
    }

    @Test
    void devraitRepondre422PourUneEnqueteAPlusieursSolutions() throws Exception {
        String json = "{" + VARIABLES + """
                ,
                "indices": [
                  {"type": "EXCLUSION", "variable": "Lieu", "valeur": "salle"},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Alice",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Chloé",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]}
                ]
                }
                """;

        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void devraitRepondre400PourUneVariableInconnue() throws Exception {
        String json = "{" + VARIABLES + """
                ,
                "indices": [
                  {"type": "EXCLUSION", "variable": "Arme", "valeur": "x"}
                ]
                }
                """;

        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void devraitRepondre400PourUnTypeDIndiceInconnu() throws Exception {
        String json = "{" + VARIABLES + """
                ,
                "indices": [
                  {"type": "TRUC"}
                ]
                }
                """;

        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }
    @Test 
    void devraitRetournerLaStructureCompleteDuJson() throws Exception{
        String json = "{" + VARIABLES + """
                ,
                "indices": [
                  {"type": "EXCLUSION", "variable": "Lieu", "valeur": "salle"},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Alice",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Chloé",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Bob",
                   "variableY": "Lieu", "valeursAutoriseesY": ["imprimante"]}
                ]
                }
                """;
        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.profondeur").exists())
                .andExpect(jsonPath("$.niveau").exists())
                .andExpect(jsonPath("$.hypothesesNecessaires").exists())
                .andExpect(jsonPath("$.etapes").isArray())
                .andExpect(jsonPath("$.etapes[0].variable").exists())
                .andExpect(jsonPath("$.etapes[0].valeur").exists())
                .andExpect(jsonPath("$.etapes[0].niveau").exists())
                .andExpect(jsonPath("$.etapes[0].cause").exists())
                .andExpect(jsonPath("$.etapes[0].dependances").isArray());
    }
    @Test
     void devraitRetournerLesEtapesAvecLeursDependances() throws Exception {

        String json = "{" + VARIABLES + """
                ,
                "indices": [
                  {"type": "EXCLUSION", "variable": "Lieu", "valeur": "salle"},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Alice",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Chloé",
                   "variableY": "Lieu", "valeursAutoriseesY": ["salle"]},
                  {"type": "IMPLICATION", "variableX": "Coupable", "valeurX": "Bob",
                   "variableY": "Lieu", "valeursAutoriseesY": ["imprimante"]}
                ]
                }
                """;

        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.etapes", hasSize(4)))
                .andExpect(jsonPath("$.etapes[0].variable").value("Lieu"))
                .andExpect(jsonPath("$.etapes[0].valeur").value("salle"))
                .andExpect(jsonPath("$.etapes[0].niveau").value(1))
                .andExpect(jsonPath("$.etapes[0].dependances", hasSize(0)))
                .andExpect(jsonPath("$.etapes[1].dependances",
                        hasItem("Lieu=salle")))
                .andExpect(jsonPath("$.etapes[2].dependances",
                        hasItem("Lieu=salle")));
    }
   @Test
    void devraitRepondre400PourUnCorpsJsonInvalide() throws Exception {

        String json = """
                {
                  "variables": {
                    "Coupable": ["Alice", "Bob"],
                  },
                  "indices": []
                }
                """;

        mockMvc.perform(post("/api/v1/deduction/difficulte")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }
}
