package fr.miage.cluedo.solveur.adapter.in.web;

import java.util.List;

public record DifficulteResponse(int profondeur, String niveau, boolean hypothesesNecessaires,
                                 List<EtapeDto> etapes) { }