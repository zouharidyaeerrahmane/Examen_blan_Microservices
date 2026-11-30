import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommerceService, errorText, until } from '../services/commerce.service';
import { Customer } from '../models/commerce';
@Component({imports:[FormsModule],template:`
<div class="page-heading"><div><p class="eyebrow">Référentiel</p><h1>Clients</h1><p class="text-secondary">Gérer les coordonnées de vos clients.</p></div><button class="btn btn-outline-secondary" (click)="load()">Actualiser</button></div>
@if (error) {<div class="alert alert-danger">{{error}}</div>}
@if (message) {<div class="alert alert-success">{{message}}</div>}
<div class="row g-4"><div class="col-xl-4"><section class="panel"><h2>{{ editing ? 'Modifier' : 'Ajouter' }}</h2><form #editor="ngForm" (ngSubmit)="save()"><label class="form-label">Nom</label><input class="form-control mb-3" name="name" type="text" [(ngModel)]="form.name" required maxlength="255"><label class="form-label">Adresse</label><input class="form-control mb-3" name="address" type="text" [(ngModel)]="form.address" required maxlength="255"><label class="form-label">Email</label><input class="form-control mb-3" name="email" type="email" [(ngModel)]="form.email" required maxlength="255"><label class="form-label">Téléphone</label><input class="form-control mb-3" name="phone" type="tel" [(ngModel)]="form.phone" required maxlength="255"><div class="d-flex gap-2"><button class="btn btn-primary" [disabled]="editor.invalid || busy">Enregistrer</button><button type="button" class="btn btn-outline-secondary" (click)="reset()">Annuler</button></div></form></section></div>
<div class="col-xl-8"><section class="panel"><h2>Liste · {{items.length}}</h2><div class="table-responsive"><table class="table align-middle"><thead><tr><th>Nom</th><th>Adresse</th><th>Email</th><th>Téléphone</th><th></th></tr></thead><tbody>@for(item of items; track item.id){<tr><td>{{ item.name }}</td><td>{{ item.address }}</td><td>{{ item.email }}</td><td>{{ item.phone }}</td><td><button class="btn btn-sm btn-outline-primary" (click)="edit(item)">Modifier</button></td></tr>} @empty {<tr><td colspan="5" class="text-secondary py-4">Aucun élément</td></tr>}</tbody></table></div></section></div></div>`})
export class CustomersPage implements OnInit {
  private api=inject(CommerceService); items:Customer[]=[]; form:Omit<Customer,'id'>={name:'',address:'',email:'',phone:''}; editing?:string; error=''; message=''; busy=false;
  ngOnInit() {void this.load();}
  async load() {try {this.items=await this.api.customers(); this.error='';} catch(e){this.error=errorText(e);}}
  edit(item:Customer) {this.editing=item.id; const {id,...data}=item; this.form={...data}; this.message='';}
  reset() {this.editing=undefined; this.form={name:'',address:'',email:'',phone:''};}
  async save() {this.busy=true;this.error='';this.message=''; const payload={...this.form}; try {const result=await this.api.saveCustomer(payload,this.editing); this.items=await until(()=>this.api.customers(), list=>list.some(x=>x.id===result.id && Object.entries(payload).every(([k,v])=>x[k as keyof Customer]===v))); this.reset(); this.message='Enregistrement effectué.';} catch(e){this.error=errorText(e);} finally{this.busy=false;}}
}
