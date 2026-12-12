import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

/** Seul endroit du front qui connaît l'URL du back : tous les appels à l'API REST passent par ici. */
export const API_URL = 'http://localhost:8080/api/v1';

export interface Info {
  name: string;
  version: string;
}
export interface IndiceDto {
  type: 'EXCLUSION' | 'IMPLICATION';
  variable?: string;
  valeur?: string;
  variableX?: string;
  valeurX?: string;
  variableY?: string;
  valeursAutoriseesY?: string[];
}

export interface EnqueteRequest {
  variables: Record<string, string[]>;
  indices: IndiceDto[];
}

export interface ResolutionResponse {
  nombreSolutions: number;
  domaines: Record<string, string[]>;
}

/** Une dimension de l'enquête (suspect, lieu, objet...) et ses valeurs possibles, dans l'ordre de l'API. */
export interface Variable {
  code: string;
  valeurs: string[];
}

export interface Indice {
  id: number;
  libelle: string;
}

export interface Enquete {
  id: number;
  titre: string;
  variables: Variable[];
  indices: Indice[];
}

export interface FiltrageRequete {
  indicesActifsIds: number[];
  /** code de variable -> valeur choisie ; vide = aucune hypothèse */
  hypothese: Record<string, string>;
}

export interface ComptageValeur {
  valeur: string;
  scenarios: number;
}

export interface ComptageVariable {
  variable: string;
  valeurs: ComptageValeur[];
}

export interface Filtrage {
  totalScenariosCompatibles: number;
  noeudsVisites: number;
  comptageParVariable: ComptageVariable[];
}

/** F3 : réponse de la vérification d'un trajet ; dureeMinimale vaut null quand aucun chemin. */
export interface VerificationTrajet {
  depart: string;
  arrivee: string;
  tempsEcoule: number;
  possible: boolean;
  dureeMinimale: number | null;
}

/** F3 v0.2.0 : le campus du jour, tel que renvoyé par GET /campus/du-jour. */
export type NiveauCampus = 'FACILE' | 'MOYENNE' | 'DIFFICILE';

export interface CampusDuJour {
  niveau: NiveauCampus;
  date: string;
  batiments: { code: string; nom: string }[];
  connexions: { depart: string; arrivee: string; duree: number }[];
}

export interface ScoreRequete {
  pseudoJoueur: string;
  indicesUtilisesIds: number[];
  /** accusation finale : une valeur pour chaque variable de l'enquête */
  hypotheseFinale: Record<string, string>;
}

export interface Score {
  id: number;
  pseudoJoueur: string;
  resolu: boolean;
  coupDeChance: boolean;
  nbIndicesUtilises: number;
  meilleurScorePossible: number;
  /** indices en trop par rapport au minimum ; null si l'accusation est fausse */
  ecart: number | null;
  scorePoints: number;
  indicesOptimauxIds: number[];
  etatsExploresBfs: number;
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);

  info(): Observable<Info> {
    return this.http.get<Info>(`${API_URL}/info`);
  }
  resoudre(requete: EnqueteRequest): Observable<ResolutionResponse> {
    return this.http.post<ResolutionResponse>(`${API_URL}/deduction/resoudre`, requete);
  }
  enquete(id: number): Observable<Enquete> {
    return this.http.get<Enquete>(`${API_URL}/joueur/enquetes/${id}`);
  }

  filtrer(enqueteId: number, requete: FiltrageRequete): Observable<Filtrage> {
    return this.http.post<Filtrage>(`${API_URL}/joueur/enquetes/${enqueteId}/filtrages`, requete);
  }

  noter(enqueteId: number, requete: ScoreRequete): Observable<Score> {
    return this.http.post<Score>(`${API_URL}/joueur/enquetes/${enqueteId}/scores`, requete);
  }

  scores(enqueteId: number): Observable<Score[]> {
    return this.http.get<Score[]>(`${API_URL}/joueur/enquetes/${enqueteId}/scores`);
  }

    /** F3 : le trajet est-il possible dans le temps écoulé ? */
  verifierTrajet(depart: string, arrivee: string, duree: number): Observable<VerificationTrajet> {
    return this.http.get<VerificationTrajet>(`${API_URL}/campus/trajets/verification`, {
      params: { depart, arrivee, duree },
    });
  }

  /** F3 v0.2.0 : le campus du jour du niveau demandé. */
  campusDuJour(niveau: NiveauCampus): Observable<CampusDuJour> {
    return this.http.get<CampusDuJour>(`${API_URL}/campus/du-jour`, { params: { niveau } });
  }

  /** F3 v0.2.0 : le trajet est-il possible sur le campus du jour ? */
  verifierTrajetDuJour(niveau: NiveauCampus, depart: string, arrivee: string, duree: number): Observable<VerificationTrajet> {
    return this.http.get<VerificationTrajet>(`${API_URL}/campus/du-jour/trajets/verification`, {
      params: { niveau, depart, arrivee, duree },
    });
  }
}