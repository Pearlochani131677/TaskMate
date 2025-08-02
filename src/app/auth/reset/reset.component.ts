import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-reset',
  templateUrl: './reset.component.html',
  styleUrls: ['./reset.component.css']
})
export class ResetComponent {
  resetForm: FormGroup;
  loading = false;
  successMessage = '';
  errorMessage = '';
  token = '';

  constructor(
    private fb: FormBuilder, 
    private http: HttpClient, 
    private route: ActivatedRoute, 
    private router: Router
  ) {
    this.resetForm = this.fb.group({
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', Validators.required]
    }, { validator: this.passwordsMatch });

    // Extract token from URL
    this.route.params.subscribe(params => {
      this.token = params['token'];
      this.validateToken();
    });
  }

  validateToken() {
    this.http.get<{ valid: boolean }>(`http://localhost:8081/validate/${this.token}`)
      .subscribe({
        next: (response) => {
          console.log("Token validation response:", response); // Log response
          if (!response.valid) {
            this.errorMessage = "Invalid or expired token.";
          } else {
            this.errorMessage = ''; // Clear error if token is valid
          }
        },
        error: (err) => {
          console.error("Token validation error:", err); // Log error
          this.errorMessage = "Invalid or expired token.";
        }
      });
  }  

  passwordsMatch(form: FormGroup) {
    return form.get('password')?.value === form.get('confirmPassword')?.value 
      ? null 
      : { mismatch: true };
  }

  onSubmit() {
    if (this.resetForm.invalid) return;

    this.loading = true;
    this.successMessage = '';
    this.errorMessage = '';

    const data = { token: this.token, password: this.resetForm.value.password };

    this.http.post('http://localhost:8081/api/reset-password', data)
      .subscribe({
        next: () => {
          this.successMessage = 'Password reset successful!';
          this.loading = false;
          setTimeout(() => this.router.navigate(['/login']), 2000);
        },
        error: () => {
          this.errorMessage = 'Something went wrong.';
          this.loading = false;
        }
      });
  }
}
