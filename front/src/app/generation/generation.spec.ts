
import { TestBed } from '@angular/core/testing';
import { of, throwError, Subject } from 'rxjs';
import { describe, it, expect, beforeEach, vi } from 'vitest';
import { Generation } from './generation';
import { GenerationService, Enquete } from './generation.service';

describe('Generation', () => {
  const enquete: Enquete = {
    id: '123',
    titre: "Fuite d'un sujet d'examen",
    description: 'Une affaire sur le campus.',
    suspects: [
      {
        nom: 'Alice',
        moyensAcces: ['CLE'],
        horairesPresence: ['NEUF_HEURES']
      }
    ],
    lieux: [
      {
        nom: 'Bibliothèque',
        moyenAccesRequis: 'ACCES_LIBRE'
      }
    ],
    horaires: ['NEUF_HEURES'],
    moyensAcces: ['CLE'],
    indices: [
      {
        variable: 'SUSPECT',
        operateur: 'DIFFERENT',
        valeur: 'Thomas',
        description: "Le coupable n'est pas Thomas."
      }
    ]
  };

  const service = {
    generer: vi.fn(),
    consulterDuJour: vi.fn()
  };

  beforeEach(async () => {
    service.generer.mockReset();
    service.consulterDuJour.mockReset();

    await TestBed.configureTestingModule({
      imports: [Generation],
      providers: [
        { provide: GenerationService, useValue: service }
      ]
    }).compileComponents();
  });

  // Tests de la v0.1.0

  it('cree le composant', () => {
    const fixture = TestBed.createComponent(Generation);
    expect(fixture.componentInstance).toBeTruthy();
  });

  it('genere une enquete', () => {
    service.generer.mockReturnValue(of(enquete));

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.generer();

    expect(service.generer).toHaveBeenCalledOnce();
    expect(component.enquete()).toEqual(enquete);
    expect(component.chargement()).toBe(false);
  });

  it('affiche les suspects et les indices', () => {
    service.generer.mockReturnValue(of(enquete));

    const fixture = TestBed.createComponent(Generation);

    fixture.componentInstance.generer();
    fixture.detectChanges();

    expect(fixture.nativeElement.textContent).toContain('Alice');
    expect(fixture.nativeElement.textContent)
      .toContain("Le coupable n'est pas Thomas.");
  });

  it('gere une erreur du backend', () => {
    service.generer.mockReturnValue(
      throwError(() => new Error('Erreur serveur'))
    );

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.generer();

    expect(component.erreur()).toBe(
      'Impossible de générer une enquête.'
    );
    expect(component.chargement()).toBe(false);
  });

  it('formate correctement les horaires et les acces', () => {
    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    expect(component.formater('NEUF_HEURES')).toBe('9h00');
    expect(component.formater('CLE')).toBe('Clé');
    expect(component.formater('ACCES_LIBRE')).toBe('Accès libre');
  });

  // Tests de la v0.2.0 : enquete du jour

  it('charge correctement l enquete du jour', () => {
    service.consulterDuJour.mockReturnValue(of(enquete));

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.consulterDuJour();

    expect(service.consulterDuJour).toHaveBeenCalledOnce();
    expect(service.generer).not.toHaveBeenCalled();
    expect(component.enquete()).toEqual(enquete);
    expect(component.mode()).toBe('quotidien');
    expect(component.chargement()).toBe(false);
    expect(component.erreur()).toBe('');
  });

  it('affiche les informations de l enquete quotidienne', () => {
    service.consulterDuJour.mockReturnValue(of(enquete));

    const fixture = TestBed.createComponent(Generation);

    fixture.componentInstance.consulterDuJour();
    fixture.detectChanges();

    const contenu = fixture.nativeElement.textContent;

    expect(contenu).toContain('Alice');
    expect(contenu).toContain('Bibliothèque');
    expect(contenu).toContain(
      'Cette affaire est commune à tous les joueurs.'
    );
  });

  it('distingue le mode quotidien du mode entrainement', () => {
    service.consulterDuJour.mockReturnValue(of(enquete));
    service.generer.mockReturnValue(of(enquete));

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.consulterDuJour();
    expect(component.mode()).toBe('quotidien');

    component.generer();
    expect(component.mode()).toBe('entrainement');

    expect(service.consulterDuJour).toHaveBeenCalledOnce();
    expect(service.generer).toHaveBeenCalledOnce();
  });

  it('gere une erreur de chargement quotidien', () => {
    service.consulterDuJour.mockReturnValue(
      throwError(() => new Error('Erreur serveur'))
    );

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.consulterDuJour();

    expect(component.erreur()).toBe(
      "Impossible de charger l'enquête du jour."
    );
    expect(component.enquete()).toBeNull();
    expect(component.chargement()).toBe(false);
  });

  it('affiche le detail de l erreur renvoyee par le backend', () => {
    service.consulterDuJour.mockReturnValue(
      throwError(() => ({
        error: {
          detail: 'Aucune enquête suffisamment différente.'
        }
      }))
    );

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.consulterDuJour();

    expect(component.erreur()).toBe(
      'Aucune enquête suffisamment différente.'
    );
    expect(component.chargement()).toBe(false);
  });

  it('empeche les requetes simultanees pendant le chargement', () => {
    const reponse = new Subject<Enquete>();

    service.consulterDuJour.mockReturnValue(reponse);

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.consulterDuJour();

    expect(component.chargement()).toBe(true);

    component.consulterDuJour();
    component.generer();

    expect(service.consulterDuJour).toHaveBeenCalledOnce();
    expect(service.generer).not.toHaveBeenCalled();

    reponse.next(enquete);
    reponse.complete();

    expect(component.chargement()).toBe(false);
    expect(component.enquete()).toEqual(enquete);
  });

  it('conserve la meme enquete lorsque le backend renvoie la meme affaire', () => {
    service.consulterDuJour.mockReturnValue(of(enquete));

    const fixture = TestBed.createComponent(Generation);
    const component = fixture.componentInstance;

    component.consulterDuJour();
    const premiereEnquete = component.enquete();

    component.consulterDuJour();

    expect(component.enquete()).toEqual(premiereEnquete);
    expect(service.consulterDuJour).toHaveBeenCalledTimes(2);
  });
});
