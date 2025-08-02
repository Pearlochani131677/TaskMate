import { Component } from '@angular/core';
import { FormControl, FormControlName, FormGroup } from '@angular/forms';
import { TaskService } from 'src/app/task.service';

@Component({
  selector: 'app-forgot-password',
  templateUrl: './forgot-password.component.html',
  styleUrls: ['./forgot-password.component.css']
})
export class ForgotPasswordComponent {
  constructor(private TaskService:TaskService){}
  emailForm = new FormGroup({
    email: new FormControl('')
  });
  
  validateAndSend() {
    console.log(this.emailForm.value);
    this.TaskService.forgot(this.emailForm.value).subscribe(()=>{
       
    })
  }
}
