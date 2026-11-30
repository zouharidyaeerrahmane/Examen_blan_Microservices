export interface Customer { id: string; name: string; address: string; email: string; phone: string; }
export interface Category { id: string; name: string; description: string; }
export type ProductStatus = 'AVAILABLE' | 'OUT_OF_STOCK' | 'PRODUCTION' | 'DISCONTINUED';
export interface Product { id: string; name: string; price: number; stockQuantity: number; status: ProductStatus; categoryId: string; }
export type OrderStatus = 'CREATED' | 'ACTIVATED' | 'ABANDONED' | 'PREPARING' | 'SHIPPED' | 'DELIVERED';
export interface LineRequest { productId: string; quantity: number; discount: number; }
export interface OrderLine extends LineRequest { id: string; unitPrice: number; }
export interface Order { id: string; customerId: string; orderDate: string; deliveryDate: string; deliveryAddress: string; status: OrderStatus; totalAmount: number; lines: OrderLine[]; }
export interface OrderRequest { customerId: string; deliveryDate: string; deliveryAddress: string; lines: LineRequest[]; }
export interface WindowStats { windowStart: number; windowEnd: number; count: number; totalAmount: number; }
export const productLabels: Record<ProductStatus,string> = {AVAILABLE:'Disponible',OUT_OF_STOCK:'Rupture',PRODUCTION:'Production',DISCONTINUED:'Abandon'};
export const orderLabels: Record<OrderStatus,string> = {CREATED:'Créée',ACTIVATED:'Activée',ABANDONED:'Abandonnée',PREPARING:'En préparation',SHIPPED:'Expédiée',DELIVERED:'Livrée'};
