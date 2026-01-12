import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HelperComponent } from './helper/helper.component';
import { HeaderBarComponent } from './header-bar/header-bar.component';
import { CupboardComponent } from './cupboard/cupboard.component';
import { LoginComponent } from './login/login.component';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { MessagesComponent } from './messages/messages.component';
import { AdminKComponent } from './admin-k/admin-k.component';
import { BasketComponent } from './basket/basket.component';
import { NewUserComponent } from './new-user/new-user.component';
import { ProgressBarComponent } from './progress-bar/progress-bar.component';
import { ClickOutsideDirective } from './directives/click-outside.directive';
import { NeedsLogComponent } from './needslog/needslog.component';
import { SortPipe } from './sort.pipe';
@NgModule({
  declarations: [
    AppComponent,
    HelperComponent,
    LoginComponent,
    HeaderBarComponent,
    CupboardComponent,
    MessagesComponent,
    AdminKComponent,
    BasketComponent,
    NewUserComponent,
    ProgressBarComponent,
    ClickOutsideDirective,
    NeedsLogComponent,
    SortPipe
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [],
  bootstrap: [AppComponent],
})
export class AppModule { }
