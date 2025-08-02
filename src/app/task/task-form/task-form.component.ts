// import { Component, OnInit } from '@angular/core';
// import { FormControl, FormGroup } from '@angular/forms';
// import { TaskService } from '../task.service';

// @Component({
//   selector: 'app-task-form',
//   templateUrl: './task-form.component.html',
//   styleUrls: ['./task-form.component.css']
// })
// export class TaskFormComponent implements OnInit{
//  title='task';
//  tasks:any;
//  editYN=false;
//  constructor(private TaskService:TaskService){}

//  ngOnInit(): void {
//      this.getTask();
//  }
//   form=new FormGroup({
//     id:new FormControl(''),
//     task:new FormControl(''),
//     description:new FormControl(''),
//     isCompleted:new FormControl(false),
//   })

//   addTask(){
//     console.log(this.form.value)
//     this.TaskService.create(this.form.value).subscribe(()=>{
//       this.getTask();
//       console.log("inserted")})
// }

//   getTask(){
//       this.TaskService.getTasks().subscribe((value: any)=>this.tasks=value)
//   }

//   // editTask(task:any){
//   //   console.log(task)
//   // this.editYN=true;
//   //   this.form.patchValue({
//   //     task:task.task
//   //   })
//   // }

//   loadTaskForEditing(task: any) {
//     this.editYN = true;
//     this.form.patchValue({
//       id: task.id,
//       task: task.task,
//       description: task.description,
//       isCompleted: task.isCompleted
//     });
//   }

//   editTask(task: any) {
//     console.log(task);
//     this.editYN = true;
//     this.form.patchValue({
//       id: task.id,
//       task: task.task,
//       description: task.description,
//       isCompleted: task.isCompleted
//     });
//   }

// // updateTask(){
// //   console.log(this.form.value)
// //   this.TaskService.editTask(this.form.value).subscribe(()=>{
// //     this.getTask()
// //     this.editYN=false;
// //     this.form.setValue({
// //       id:'',
// //       title:'',
// //       description:'',
// //       isCompleted:false

// //     })
// //     console.log("updated")
// //   })
// // }

// updateTask() {
//   console.log(this.form.value);
//   this.TaskService.editTask(this.form.value).subscribe(() => {
//     this.getTask();
//     this.editYN = false;
//     this.form.setValue({
//       id: '',
//       task: '',  // Corrected field name
//       description: '',
//       isCompleted: false
//     });
//     console.log("Updated");
//   });
// }

// }

import { Component, EventEmitter, Input, Output } from '@angular/core';
import { TaskService } from '../../task.service';

@Component({
  selector: 'app-task-form',
  templateUrl: './task-form.component.html',
  styleUrls: ['./task-form.component.css'],
})
export class TaskFormComponent {
  @Output() taskAdded = new EventEmitter();
  @Input() selectedTask: any = null;

  task = {
    id: null,
    task: '',
    description: '',
    isCompleted: false,
  };

  constructor(private taskService: TaskService) {}

  ngOnChanges() {
    if (this.selectedTask) {
      this.task = { ...this.selectedTask };
    } else {
      this.resetForm();
    }
  }

  addTask() {
    this.taskService.create(this.task).subscribe(() => {
      this.taskAdded.emit();
      this.resetForm();
    });
  }

  updateTask() {
    this.taskService.editTask(this.task).subscribe(() => {
      this.taskAdded.emit();
      this.resetForm();
    });
  }

  resetForm() {
    this.task = { id: null, task: '', description: '', isCompleted: false };
  }
}
