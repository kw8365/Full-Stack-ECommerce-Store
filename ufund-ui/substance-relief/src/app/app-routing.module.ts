import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { HelperComponent } from './helper/helper.component';
import { HeaderBarComponent } from './header-bar/header-bar.component';
import { AdminKComponent } from './admin-k/admin-k.component';
import { NewUserComponent } from './new-user/new-user.component';
const routes: Routes = [
  { path: "", redirectTo: "/login", pathMatch: "full"},
  { path: "login", component: LoginComponent},
  { path: "helper", component: HelperComponent},
  { path: 'admin-k', component: AdminKComponent },
  { path: 'new-user', component: NewUserComponent},
  { path: '**', redirectTo: '/login' },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
