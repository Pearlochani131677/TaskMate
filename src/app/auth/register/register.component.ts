import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent implements OnInit {
  registerForm!: FormGroup;
  submitted = false;
  apiUrl = 'http://localhost:8081/register';  // ✅ API Endpoint

  constructor(private fb: FormBuilder, private http: HttpClient) {}

  ngOnInit() {
    this.registerForm = this.fb.group(
      {
        username: ['', [Validators.required, Validators.minLength(3)]],
        email: ['', [Validators.required, Validators.email]],
        password: ['', [Validators.required, Validators.minLength(6)]],
        confirmPassword: ['', [Validators.required]],  // ✅ Confirm Password
        mobileno: ['', [Validators.required, Validators.pattern('^[0-9]{10,11}$')]]
      },
      { validator: this.mustMatch('password', 'confirmPassword') }
    );
  }

  mustMatch(passwordKey: string, confirmPasswordKey: string) {
    return (formGroup: FormGroup) => {
      const password = formGroup.controls[passwordKey];
      const confirmPassword = formGroup.controls[confirmPasswordKey];
      if (confirmPassword.errors && !confirmPassword.errors['mustMatch']) {
        return;
      }
      if (password.value !== confirmPassword.value) {
        confirmPassword.setErrors({ mustMatch: true });
      } else {
        confirmPassword.setErrors(null);
      }
    };
  }

  get f() {
    return this.registerForm.controls;
  }

  onSubmit() {
    this.submitted = true;
    if (this.registerForm.invalid) {
      return;
    }

    const formData = {
      username: this.f['username'].value,
      email: this.f['email'].value,
      password: this.f['password'].value,
      confirmPassword: this.f['confirmPassword'].value,
      mobileno: this.f['mobileno'].value
    };

    console.log('Submitting:', formData); 

    this.http.post(this.apiUrl, formData).subscribe(
      response => {
        console.log('Success:', response);
        alert('Registration Successful!');
      },
      error => {
        console.error('Error:', error);
        alert('Registration Failed!');
      }
    );
  }
}
