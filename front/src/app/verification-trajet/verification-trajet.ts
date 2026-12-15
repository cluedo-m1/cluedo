import { Component, inject, signal } from '@angular/core';
import { ApiService, CampusDuJour, NiveauCampus, VerificationTrajet } from '../api.service';

@Component({
  selector: 'app-verification-trajet',
  templateUrl: './verification-trajet.html',
})
export class VerificationTrajetPage {
  private readonly api = inject(ApiService);

  protected readonly niveaux: NiveauCampus[] = ['FACILE', 'MOYENNE', 'DIFFICILE'];
  protected readonly niveau = signal<NiveauCampus>('FACILE');
  protected readonly campus = signal<CampusDuJour | null>(null);

  protected readonly resultat = signal<VerificationTrajet | null>(null);
  protected readonly erreur = signal('');

  constructor() {
    this.chargerCampus('FACILE');   // au démarrage, on affiche le campus facile du jour
  }

  /** Charge le campus du jour du niveau choisi : il remplit les listes de bâtiments. */
  protected chargerCampus(niveau: NiveauCampus): void {
    this.niveau.set(niveau);
    this.resultat.set(null);
    this.erreur.set('');
    this.api.campusDuJour(niveau).subscribe({
      next: (c) => this.campus.set(c),
      error: (e) => this.erreur.set(e.error?.detail ?? e.error?.title ?? `Erreur HTTP ${e.status}`),
    });
  }

  protected verifier(depart: string, arrivee: string, duree: string): void {
    this.erreur.set('');
    this.resultat.set(null);
    this.api.verifierTrajetDuJour(this.niveau(), depart, arrivee, Number(duree)).subscribe({
      next: (r) => this.resultat.set(r),
      error: (e) => this.erreur.set(e.error?.detail ?? e.error?.title ?? `Erreur HTTP ${e.status}`),
    });
  }
}