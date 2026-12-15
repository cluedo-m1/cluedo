import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { API_URL, Score } from '../../api.service';
import { AccusationFinale } from './accusation-finale';

describe('AccusationFinale', () => {
  const URL = `${API_URL}/joueur/enquetes/2/scores`;
  const enquete = {
    id: 2,
    titre: 'Le serveur de notes piraté',
    variables: [{ code: 'SUSPECT', valeurs: ['Dr. Moreau'] }],
    indices: [
      { id: 6, libelle: 'Indice inutile' },
      { id: 10, libelle: 'Indice optimal' },
    ],
  };
  const score: Score = {
    id: 1,
    pseudoJoueur: 'Nathan',
    resolu: true,
    coupDeChance: false,
    nbIndicesUtilises: 2,
    meilleurScorePossible: 1,
    ecart: 1,
    scorePoints: 85,
    indicesOptimauxIds: [10],
    etatsExploresBfs: 3,
  };

  let fixture: ComponentFixture<AccusationFinale>;
  let http: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AccusationFinale],
      providers: [provideHttpClient(), provideHttpClientTesting()],
    }).compileComponents();
    fixture = TestBed.createComponent(AccusationFinale);
    http = TestBed.inject(HttpTestingController);
    fixture.componentRef.setInput('enquete', enquete);
    fixture.componentRef.setInput('indicesActifs', new Set([6, 10]));
    fixture.componentRef.setInput('hypothese', { SUSPECT: 'Dr. Moreau' });
    fixture.detectChanges();
  });

  afterEach(() => http.verify());

  const bouton = (): HTMLButtonElement => fixture.nativeElement.querySelector('button.soumettre');

  function saisirPseudo(valeur: string): void {
    const champ: HTMLInputElement = fixture.nativeElement.querySelector('#pseudo');
    champ.value = valeur;
    champ.dispatchEvent(new Event('input'));
    fixture.detectChanges();
  }

  function accuser(): void {
    saisirPseudo('Nathan');
    bouton().click();
    fixture.detectChanges();
  }

  it('A1 : le bouton reste inactif sans pseudo ou avec une accusation incomplete', () => {
    expect(bouton().disabled).toBe(true);
    saisirPseudo('Nathan');
    expect(bouton().disabled).toBe(false);
    fixture.componentRef.setInput('hypothese', {});
    fixture.detectChanges();
    expect(bouton().disabled).toBe(true);
  });

  it('A2 : envoie l accusation, affiche la comparaison, les indices optimaux et l historique', () => {
    accuser();
    const post = http.expectOne(URL);
    expect(post.request.method).toBe('POST');
    expect(post.request.body).toEqual({
      pseudoJoueur: 'Nathan',
      indicesUtilisesIds: [6, 10],
      hypotheseFinale: { SUSPECT: 'Dr. Moreau' },
    });
    post.flush(score);
    http.expectOne(URL).flush([score]);
    fixture.detectChanges();

    const texte = fixture.nativeElement.textContent;
    expect(texte).toContain('85 points');
    expect(texte).toContain('le meilleur score possible était');
    expect(fixture.nativeElement.querySelector('.optimaux').textContent).toContain('Indice optimal');
    expect(fixture.nativeElement.querySelector('.optimaux').textContent).not.toContain('Indice inutile');
    expect(fixture.nativeElement.querySelectorAll('tbody tr')).toHaveLength(1);
  });

  it('A3 : signale le coup de chance', () => {
    accuser();
    http.expectOne(URL).flush({ ...score, coupDeChance: true, scorePoints: 50 });
    http.expectOne(URL).flush([]);
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('.chance')).not.toBeNull();
  });

  it('A4 : affiche le detail d une erreur de l API', () => {
    accuser();
    http
      .expectOne(URL)
      .flush({ detail: "L'enquête complète n'a pas une solution unique" }, { status: 400, statusText: 'KO' });
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[role="alert"]').textContent).toContain('solution unique');
    expect(bouton().disabled).toBe(false);
  });
});
