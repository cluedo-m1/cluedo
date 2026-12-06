package fr.miage.cluedo.solveur.adapter.in.web;

import java.util.List;

public record EtapeDto(String variable, String valeur, int niveau, String cause, List<String> dependances) { }