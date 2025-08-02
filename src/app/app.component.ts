import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CookieService } from 'ngx-cookie-service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'TODO_APP_API';
  selectedTask: any = null;
  isLoggedIn:any;

  constructor(public cookieService:CookieService,private router:Router){}

  resetSelectedTask() {
    this.selectedTask = null;
  }

  logout(){
    this.cookieService.deleteAll();
    this.router.navigate(['/login'])
  }
}
