import { Routes } from '@angular/router';
import { CustomersPage } from './pages/customers.page';
import { CategoriesPage } from './pages/categories.page';
import { ProductsPage } from './pages/products.page';
import { OrdersPage } from './pages/orders.page';
import { AnalyticsPage } from './pages/analytics.page';
export const routes: Routes = [{path:'',pathMatch:'full',redirectTo:'analytics'},{path:'customers',component:CustomersPage},{path:'categories',component:CategoriesPage},{path:'products',component:ProductsPage},{path:'orders',component:OrdersPage},{path:'analytics',component:AnalyticsPage},{path:'**',redirectTo:'analytics'}];
