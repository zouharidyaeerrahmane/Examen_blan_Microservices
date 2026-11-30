import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommerceService, errorText, until } from '../services/commerce.service';
import { Category } from '../models/commerce';
@Component({imports:[FormsModule],template:`
<div class="page-heading"><div><p class="eyebrow">Référentiel</p><h1>Catégories</h1><p class="text-secondary">Organiser le catalogue de produits.</p></div><button class="btn btn-outline-secondary" (click)="load()">Actualiser</button></div>
@if (error) {<div class="alert alert-danger">{{error}}</div>}
@if (message) {<div class="alert alert-success">{{message}}</div>}
<div class="row g-4"><div class="col-xl-4"><section class="panel"><h2>{{ editing ? 'Modifier' : 'Ajouter' }}</h2><form #editor="ngForm" (ngSubmit)="save()"><label class="form-label">Nom</label><input class="form-control mb-3" name="name" type="text" [(ngModel)]="form.name" required maxlength="255"><label class="form-label">Description</label><input class="form-control mb-3" name="description" type="text" [(ngModel)]="form.description" required maxlength="500"><div class="d-flex gap-2"><button class="btn btn-primary" [disabled]="editor.invalid || busy">Enregistrer</button><button type="button" class="btn btn-outline-secondary" (click)="reset()">Annuler</button></div></form></section></div>
<div class="col-xl-8"><section class="panel"><h2>Liste · {{items.length}}</h2><div class="table-responsive"><table class="table align-middle"><thead><tr><th>Nom</th><th>Description</th><th></th></tr></thead><tbody>@for(item of items; track item.id){<tr><td>{{ item.name }}</td><td>{{ item.description }}</td><td><button class="btn btn-sm btn-outline-primary" (click)="edit(item)">Modifier</button></td></tr>} @empty {<tr><td colspan="3" class="text-secondary py-4">Aucun élément</td></tr>}</tbody></table></div></section></div></div>`})
export class CategoriesPage implements OnInit {
  private api=inject(CommerceService); items:Category[]=[]; form:Omit<Category,'id'>={name:'',description:''}; editing?:string; error=''; message=''; busy=false;
  ngOnInit() {void this.load();}
  async load() {try {this.items=await this.api.categories(); this.error='';} catch(e){this.error=errorText(e);}}
  edit(item:Category) {this.editing=item.id; const {id,...data}=item; this.form={...data}; this.message='';}
  reset() {this.editing=undefined; this.form={name:'',description:''};}
  async save() {this.busy=true;this.error='';this.message=''; const payload={...this.form}; try {const result=await this.api.saveCategory(payload,this.editing); this.items=await until(()=>this.api.categories(), list=>list.some(x=>x.id===result.id && Object.entries(payload).every(([k,v])=>x[k as keyof Category]===v))); this.reset(); this.message='Enregistrement effectué.';} catch(e){this.error=errorText(e);} finally{this.busy=false;}}
}
