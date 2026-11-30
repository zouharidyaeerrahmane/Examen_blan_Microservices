import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
@Component({selector:'app-root',imports:[RouterLink,RouterLinkActive,RouterOutlet],template:`
<header class="topbar"><div class="container-fluid px-4 py-3 d-flex flex-wrap align-items-center gap-3"><a class="brand" routerLink="/analytics">Commerce<span> / distribué</span></a>
<nav class="d-flex flex-wrap gap-1 ms-lg-auto"><a routerLink="/analytics" routerLinkActive="active">Tableau de bord</a><a routerLink="/customers" routerLinkActive="active">Clients</a><a routerLink="/categories" routerLinkActive="active">Catégories</a><a routerLink="/products" routerLinkActive="active">Produits</a><a routerLink="/orders" routerLinkActive="active">Commandes</a></nav></div></header>
<main class="container-fluid workspace px-4 py-4"><router-outlet /></main><footer class="text-center small text-secondary py-3">Distributed Commerce · ZOUHARI Dyae errahmane</footer>`})
export class AppComponent {}
