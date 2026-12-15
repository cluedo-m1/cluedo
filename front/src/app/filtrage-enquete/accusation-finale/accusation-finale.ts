import { HttpErrorResponse } from '@angular/common/http';
import { Component, computed, inject, input, signal } from '@angular/core';
import { ApiService, Enquete, Score } from '../../api.service';

/**
 * Accusation finale : l'hypothèse et les indices cochés sur l'écran sont envoyés au back, qui les note.
 * Aucun calcul de score ici : ce composant n'affiche que ce que l'API renvoie.
 */
@Component({
  selector: 'app-accusation-finale',
  styleUrl: './accusation-finale.css',
  templateUrl: './accusation-finale.html',
})
export class AccusationFinale {
  private readonly api = inject(ApiService);

  readonly enquete = input.required<Enquete>();
  readonly indicesActifs = input.required<ReadonlySet<number>>();
  readonly hypothese = input.required<Readonly<Record<string, string>>>();

  protected readonly pseudo = signal('');
  protected readonly score = signal<Score | null>(null);
  protected readonly historique = signal<Score[]>([]);
  protected readonly erreur = signal('');
  protected readonly envoiEnCours = signal(false);

  protected readonly pret = computed(
    () => this.pseudo().trim() !== '' && this.enquete().variables.every((v) => !!this.hypothese()[v.code]),
  );

  protected readonly indicesOptimaux = computed(() => {
    const optimaux = new Set(this.score()?.indicesOptimauxIds);
    return this.enquete().indices.filter((indice) => optimaux.has(indice.id));
  });

  protected soumettre(): void {
    // Un double clic ne doit pas enregistrer deux parties
    this.envoiEnCours.set(true);
    this.erreur.set('');
    this.score.set(null);
    this.api
      .noter(this.enquete().id, {
        pseudoJoueur: this.pseudo().trim(),
        indicesUtilisesIds: [...this.indicesActifs()],
        hypotheseFinale: this.hypothese(),
      })
      .subscribe({
        next: (score) => {
          this.score.set(score);
          this.envoiEnCours.set(false);
          this.chargerHistorique();
        },
        error: (e) => {
          this.erreur.set(this.message(e));
          this.envoiEnCours.set(false);
        },
      });
  }

  private chargerHistorique(): void {
    this.api.scores(this.enquete().id).subscribe({
      next: (historique) => this.historique.set(historique),
      error: (e) => this.erreur.set(this.message(e)),
    });
  }

  private message(e: HttpErrorResponse): string {
    return e.error?.detail ?? e.error?.title ?? `Erreur HTTP ${e.status}`;
  }
}
