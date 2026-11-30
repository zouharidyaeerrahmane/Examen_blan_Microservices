import { Component, inject, OnInit, OnDestroy } from '@angular/core';
import { DatePipe, DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subscription, timer, exhaustMap, catchError, EMPTY } from 'rxjs';
import { CommerceService, errorText } from '../services/commerce.service';
import { WindowStats } from '../models/commerce';
@Component({imports:[DatePipe,DecimalPipe,FormsModule],template:`
<div class="page-heading"><div><p class="eyebrow">Kafka Streams · Fenêtre 5 secondes</p><h1>Tableau de bord</h1><p class="text-secondary">Commandes activées et montants nets, actualisés toutes les 2 secondes.</p></div><select class="form-select range-select" [(ngModel)]="seconds" (ngModelChange)="refresh()"><option [ngValue]="60">Dernière minute</option><option [ngValue]="300">5 dernières minutes</option><option [ngValue]="3600">Dernière heure</option><option [ngValue]="86400">24 dernières heures</option></select></div>
@if(error){<div class="alert alert-warning">{{error}}</div>}
<div class="row g-3 mb-4"><div class="col-md-4"><section class="panel metric"><p>Commandes activées</p><strong>{{count}}</strong></section></div><div class="col-md-4"><section class="panel metric"><p>Montant total net</p><strong>{{total | number:'1.2-2'}}</strong></section></div><div class="col-md-4"><section class="panel metric"><p>Dernière actualisation</p><strong class="fs-4">{{updated ? (updated | date:'HH:mm:ss') : '—'}}</strong></section></div></div>
<section class="panel"><h2>Statistiques par fenêtre de 5 s</h2><p class="text-secondary">Bornes temporelles et nombre de commandes. Les fenêtres vides ne sont pas produites par Kafka Streams.</p><div class="table-responsive"><table class="table align-middle"><thead><tr><th>Début</th><th>Fin</th><th>Nombre</th><th>Activité</th><th>Montant net</th></tr></thead><tbody>@for(w of windows;track w.windowStart){<tr><td>{{w.windowStart | date:'dd/MM HH:mm:ss'}}</td><td>{{w.windowEnd | date:'HH:mm:ss'}}</td><td>{{w.count}}</td><td style="min-width:110px"><div class="bar-track"><div class="bar" [style.width.%]="100*w.count/maxCount"></div></div></td><td>{{w.totalAmount | number:'1.2-2'}}</td></tr>}@empty{<tr><td colspan="5" class="text-secondary py-4">Aucune fenêtre disponible. Activez une commande pour alimenter le tableau.</td></tr>}</tbody></table></div></section>`})
export class AnalyticsPage implements OnInit,OnDestroy {
  private api=inject(CommerceService);private sub?:Subscription;seconds=300;windows:WindowStats[]=[];error='';updated?:Date;
  get count(){return this.windows.reduce((n,w)=>n+w.count,0);}get total(){return this.windows.reduce((n,w)=>n+w.totalAmount,0);}get maxCount(){return Math.max(1,...this.windows.map(w=>w.count));}
  ngOnInit(){this.refresh();}ngOnDestroy(){this.sub?.unsubscribe();}
  refresh(){this.sub?.unsubscribe();this.windows=[];this.updated=undefined;this.sub=timer(0,2000).pipe(exhaustMap(()=>this.api.stats(this.seconds).pipe(catchError(e=>{this.error=errorText(e);return EMPTY;})))).subscribe(data=>{this.windows=[...data].sort((a,b)=>b.windowStart-a.windowStart);this.updated=new Date();this.error='';});}
}
