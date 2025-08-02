import { HttpClient} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { CookieService } from 'ngx-cookie-service';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TaskService {
  userId!: number;

  constructor(private http:HttpClient, public cookieService:CookieService) { }

  ngOnInit(): void {
    this.userId = +this.cookieService.get('userId');
    this.getTasks(this.userId);
  }  
    create(body:any):Observable<any>{
    return this.http.post("http://localhost:8081/create",body)
    }
    getTasks(userId:number):Observable<any>{
      return this.http.get(`http://localhost:8081/tasks/${userId}`,{withCredentials:true})
    }

    forgot(emailBody:any):Observable<any>{
      return this.http.post('http://localhost:8081/forgot',emailBody)
    }
    toggleTask(id:number,body:any):Observable<any>{
        return this.http.patch(`http://localhost:8081/toggle/${id}`,body)
    }

    editTask(body:any):Observable<any>{
      return this.http.put("http://localhost:8081/edit",body)
  }
  // deleteTask(id: number): Observable<any> {
  //   return this.http.delete(`http://localhost:8081/delete/${id}`);
  // }
  
  registerUser(userData: any): Observable<any> {
    return this.http.post(`localhost:8081/register`, userData);
  }


  // loginUser(userData: any): Observable<any> {
  //   return this.http.post(`${this.apiUrl}/login`, userData);
  // }
}
