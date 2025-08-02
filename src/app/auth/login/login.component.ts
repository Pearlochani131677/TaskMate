import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { CookieService } from 'ngx-cookie-service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  loginForm: FormGroup;
  loading = false;
  successMessage = '';
  errorMessage = '';
  userId=''

  constructor(private fb: FormBuilder, private http: HttpClient, private router: Router, private cookieService: CookieService) {
    this.loginForm = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.loginForm.invalid) return;

    this.loading = true;
    this.successMessage = '';
    this.errorMessage = '';

    this.http.post('http://localhost:8081/login', this.loginForm.value)
      .subscribe({
        next: (response: any) => {
          console.log('Response:', response);
          if (response.validYN === 1) {
            this.successMessage = 'Login successful!';
            this.cookieService.set('userId', response.userId);
            this.cookieService.set('token',response.token);
            this.cookieService.set('isLoggedIn',"1")
            this.router.navigate(['/tasks']);
          } else {
            this.errorMessage = 'Account is inactive. Contact Pearl.';
          }

          this.loading = false;
        },
        error: (error) => {
          this.errorMessage = 'Invalid Credentials';
          this.loading = false;
          console.error('Error:', error);
        }
      });
  }
}