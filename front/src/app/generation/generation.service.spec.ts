
import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import {
  provideHttpClientTesting,
  HttpTestingController
} from '@angular/common/http/testing';

import {
  describe,
  it,
  expect,
  beforeEach,
  afterEach
} from 'vitest';

import { GenerationService, Enquete } from './generation.service';
import { API_URL } from '../api.service';

describe('GenerationService', () => {
  let service: GenerationService;
  let http: HttpTestingController;

  const enquete: Enquete = {
    id: '123',
    titre: "Fuite d'un sujet d'examen",
    description: 'Une affaire sur le campus.',
    suspects: [],
    lieux: [],
    horaires: [],
    moyensAcces: [],
    indices: []
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        GenerationService,
        provideHttpClient(),
        provideHttpClientTesting()
      ]
    });

    service = TestBed.inject(GenerationService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    http.verify();
  });

  it('genere une enquete avec une requete POST', () => {
    let resultat: Enquete | undefined;

    service.generer().subscribe(reponse => {
      resultat = reponse;
    });

    const requete = http.expectOne(
      `${API_URL}/enquetes`
    );

    expect(requete.request.method).toBe('POST');
    expect(requete.request.body).toEqual({});

    requete.flush(enquete);

    expect(resultat).toEqual(enquete);
  });

  it('consulte l enquete du jour avec une requete GET', () => {
    let resultat: Enquete | undefined;

    service.consulterDuJour().subscribe(reponse => {
      resultat = reponse;
    });

    const requete = http.expectOne(
      `${API_URL}/enquetes/du-jour`
    );

    expect(requete.request.method).toBe('GET');
    expect(requete.request.body).toBeNull();

    requete.flush(enquete);

    expect(resultat).toEqual(enquete);
  });

  it('consulte une enquete existante par son identifiant', () => {
    let resultat: Enquete | undefined;

    service.consulter('123').subscribe(reponse => {
      resultat = reponse;
    });

    const requete = http.expectOne(
      `${API_URL}/enquetes/123`
    );

    expect(requete.request.method).toBe('GET');

    requete.flush(enquete);

    expect(resultat).toEqual(enquete);
  });
});
