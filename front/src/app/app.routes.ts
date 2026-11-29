
import { Routes } from '@angular/router';
import { Generation } from './generation/generation';
import { FiltrageEnquete } from './filtrage-enquete/filtrage-enquete';
import { VerificationTrajetPage } from './verification-trajet/verification-trajet';

export const routes: Routes = [
    // Page d'accueil
    { path: '', pathMatch: 'full', redirectTo: 'enquetes/1' },

    // F1 : génération automatique d'enquêtes
    { path: 'generation', component: Generation },

    // Filtrage des enquêtes
    { path: 'enquetes/:id', component: FiltrageEnquete },

    // F3 : vérification d'un trajet sur le graphe du campus
    { path: 'trajets', component: VerificationTrajetPage },
];
