package fr.miage.cluedo.solveur.adapter.in.web;

import java.util.List;

/** dependances : une chaîne "Variable=valeur" par étape dont celle-ci dépend. */
public record EtapeDto(String variable, String valeur, int niveau, String cause, List<String> dependances) { }