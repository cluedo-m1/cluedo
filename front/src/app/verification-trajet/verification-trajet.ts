import { Component, inject, signal } from '@angular/core';
import { ApiService, VerificationTrajet } from '../api.service';

@Component({
  selector: 'app-verification-trajet',
  templateUrl: './verification-trajet.html',
})
export class VerificationTrajetPage {
  private readonly api = inject(ApiService);

  protected readonly resultat = signal<VerificationTrajet | null>(null);
  protected readonly erreur = signal('');

  protected verifier(depart: string, arrivee: string, duree: string): void {
    this.erreur.set('');
    this.resultat.set(null);
    this.api.verifierTrajet(depart.trim().toUpperCase(), arrivee.trim().toUpperCase(), Number(duree)).subscribe({
      next: (r) => this.resultat.set(r),
      error: (e) => this.erreur.set(e.error?.detail ?? e.error?.title ?? `Erreur HTTP ${e.status}`),
    });
  }
}