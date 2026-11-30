import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { DecimalPipe } from '@angular/common';
import { CommerceService, errorText, until } from '../services/commerce.service';
import { Product, Category, ProductStatus, productLabels } from '../models/commerce';
@Component({imports:[FormsModule,DecimalPipe],template:`
<div class="page-heading"><div><p class="eyebrow">Catalogue</p><h1>Produits</h1><p class="text-secondary">Prix, stock et disponibilité.</p></div><button class="btn btn-outline-secondary" (click)="load()">Actualiser</button></div>
@if(error){<div class="alert alert-danger">{{error}}</div>} @if(message){<div class="alert alert-success">{{message}}</div>}
<div class="row g-4"><div class="col-xl-4"><section class="panel"><h2>{{editing?'Modifier le produit':'Nouveau produit'}}</h2>
<form #editor="ngForm" (ngSubmit)="save()"><label class="form-label">Nom</label><input class="form-control mb-3" name="name" [(ngModel)]="form.name" required maxlength="255">
<label class="form-label">Catégorie</label><select class="form-select mb-3" name="category" [(ngModel)]="form.categoryId" required><option value="">Sélectionner</option>@for(c of categories;track c.id){<option [value]="c.id">{{c.name}}</option>}</select>
<label class="form-label">Prix</label><input class="form-control mb-3" type="number" name="price" min="0" step="0.01" [(ngModel)]="form.price" required>
<label class="form-label">Quantité en stock</label><input class="form-control mb-3" type="number" name="stock" min="0" step="1" [(ngModel)]="form.stockQuantity" required>
<label class="form-label">État</label><select class="form-select mb-3" name="status" [(ngModel)]="form.status">@for(s of statuses;track s){<option [value]="s">{{labels[s]}}</option>}</select>
<button class="btn btn-primary me-2" [disabled]="editor.invalid || busy">Enregistrer</button><button type="button" class="btn btn-outline-secondary" (click)="reset()">Annuler</button></form></section></div>
<div class="col-xl-8"><section class="panel"><h2>Catalogue · {{items.length}}</h2><div class="table-responsive"><table class="table align-middle"><thead><tr><th>Produit</th><th>Catégorie</th><th>Prix</th><th>Stock</th><th>État</th><th></th></tr></thead><tbody>@for(item of items;track item.id){<tr><td>{{item.name}}</td><td>{{categoryName(item.categoryId)}}</td><td>{{item.price | number:'1.2-2'}}</td><td>{{item.stockQuantity}}</td><td><span class="status">{{labels[item.status]}}</span></td><td><button class="btn btn-sm btn-outline-primary" (click)="edit(item)">Modifier</button></td></tr>}@empty{<tr><td colspan="6" class="text-secondary">Aucun produit</td></tr>}</tbody></table></div></section></div></div>`})
export class ProductsPage implements OnInit {
  private api=inject(CommerceService); items:Product[]=[]; categories:Category[]=[]; labels=productLabels; statuses=Object.keys(productLabels) as ProductStatus[];
  form:Omit<Product,'id'>=this.blank(); editing?:string; busy=false; error='';message='';
  blank():Omit<Product,'id'>{return {name:'',categoryId:'',price:0,stockQuantity:1,status:'AVAILABLE'};}
  ngOnInit(){void this.load();}
  async load(){try{[this.items,this.categories]=await Promise.all([this.api.products(),this.api.categories()]);this.error='';}catch(e){this.error=errorText(e);}}
  categoryName(id:string){return this.categories.find(c=>c.id===id)?.name ?? id;}
  edit(item:Product){const {id,...data}=item;this.editing=id;this.form={...data};this.message='';}
  reset(){this.editing=undefined;this.form=this.blank();}
  async save(){this.busy=true;this.error='';this.message=''; const payload={...this.form};try{if(!Number.isInteger(payload.stockQuantity))throw new Error('Le stock doit être entier.');const result=await this.api.saveProduct(payload,this.editing);this.items=await until(()=>this.api.products(),list=>list.some(x=>x.id===result.id && Object.entries(payload).every(([k,v])=>x[k as keyof Product]===v)));this.reset();this.message='Produit enregistré.';}catch(e){this.error=errorText(e);}finally{this.busy=false;}}
}
