import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { firstValueFrom } from 'rxjs';
import { Customer, Category, Product, Order, OrderRequest, LineRequest, OrderStatus, WindowStats } from '../models/commerce';
@Injectable({providedIn:'root'})
export class CommerceService {
  private http = inject(HttpClient);
  customers() {return firstValueFrom(this.http.get<Customer[]>('/api/customer/query/customers'));}
  categories() {return firstValueFrom(this.http.get<Category[]>('/api/inventory/query/categories'));}
  products() {return firstValueFrom(this.http.get<Product[]>('/api/inventory/query/products'));}
  orders() {return firstValueFrom(this.http.get<Order[]>('/api/order/query/orders'));}
  stats(seconds: number) {return this.http.get<WindowStats[]>('/api/analytics/stats',{params:{seconds}});}
  saveCustomer(value: Omit<Customer,'id'>, id?: string) {return this.save('/api/customer/commands/customers',value,id);}
  saveCategory(value: Omit<Category,'id'>, id?: string) {return this.save('/api/inventory/commands/categories',value,id);}
  saveProduct(value: Omit<Product,'id'>, id?: string) {return this.save('/api/inventory/commands/products',value,id);}
  createOrder(value: OrderRequest) {return this.save('/api/order/commands/orders',value);}
  updateLines(id: string, lines: LineRequest[]) {return firstValueFrom(this.http.put<{id:string}>(`/api/order/commands/orders/${id}/lines`,{lines}));}
  changeStatus(id: string, status: OrderStatus) {return firstValueFrom(this.http.patch<{id:string}>(`/api/order/commands/orders/${id}/status`,{status}));}
  private save(url:string, value:unknown, id?:string) {return firstValueFrom(id ? this.http.put<{id:string}>(`${url}/${id}`,value) : this.http.post<{id:string}>(url,value));}
}
export function errorText(e: unknown): string {
  if (e instanceof HttpErrorResponse) return e.error?.message || e.error?.detail || `Erreur HTTP ${e.status || 'réseau'}`;
  return e instanceof Error ? e.message : 'Erreur inattendue';
}
export async function until<T>(load:()=>Promise<T>, ready:(value:T)=>boolean):Promise<T> {
  let value = await load();
  for (let i=0; i<20 && !ready(value); i++) { await new Promise(r=>setTimeout(r,300)); value=await load(); }
  if (!ready(value)) throw new Error('Commande acceptée, projection en attente. Actualisez la liste.');
  return value;
}
