// import { Component, OnInit } from '@angular/core';
// import { TaskService } from '../task.service';  // ✅ Import TaskService
// import { TaskFormComponent } from '../task-form/task-form.component';

// @Component({
//   selector: 'app-task-list',
//   templateUrl: './task-list.component.html',
//   styleUrls: ['./task-list.component.css']
// })
// export class TaskListComponent implements OnInit {
//   tasks: any[] = []; // ✅ Store tasks here

//   constructor(private taskService: TaskService,private taskForm: TaskFormComponent) {}

//   ngOnInit() {
//     this.fetchTasks();
//   }

//   // toggleTask(task: any) {
//   //   task.isCompleted = !task.isCompleted;
//   //   console.log(task);
//   //   //This is known as conditional styling
//   //   console.log(`Task "${task.task}" marked as`, task.isCompleted ? 'Completed' : 'Not Completed');

//   //   const body={
//   //     isCompleted:task.isCompleted
//   //   }
//   //   this.taskService.toggleTask(task.id,body).subscribe((val)=>{
//   //     console.log("Done")
//   //   });
//   // }

//   toggleTask(task: any) {
//     task.isCompleted = !task.isCompleted;

//     const body = {
//       id: task.id,  // Include ID
//       isCompleted: task.isCompleted
//     };

//     this.taskService.toggleTask(task.id, body).subscribe(() => {
//       console.log(`Task "${task.task}" marked as ${task.isCompleted ? 'Completed' : 'Not Completed'}`);
//     });
//   }

//   editTask(task: any) {
//     console.log("Editing Task:", task);
//     this.taskForm.loadTaskForEditing(task); // Pass the task to TaskFormComponent
//   }

//   // editTask(task:any){
//   //   console.log(task)
//   //   this.form.patchValue({
//   //     title:task.task
//   //   })
//   // }

//   fetchTasks() {
//     this.taskService.getTasks().subscribe(
//       (data) => {
//         console.log("Fetched tasks:", data);
//         this.tasks = data;
//       },
//       (error) => console.error("Error fetching tasks:", error)
//     );
//   }
// }

import { Component, EventEmitter, Output } from '@angular/core';
import { TaskService } from '../../task.service';

@Component({
  selector: 'app-task-list',
  templateUrl: './task-list.component.html',
  styleUrls: ['./task-list.component.css'],
})
export class TaskListComponent {
  tasks: any[] = [];
  @Output() editTaskEvent = new EventEmitter();

  constructor(private taskService: TaskService) {}

  ngOnInit() {
    this.loadTasks();
  }

  // loadTasks() {
  //   const userId = +this.taskService.cookieService.get('userId'); 
  //   this.taskService.getTasks(userId).subscribe((tasks) => {
  //     this.tasks = tasks;
  //   });
  // }
  
  loadTasks() {
    const userId = this.taskService.cookieService.get('userId');
    console.log("UserID from Cookie:", userId);
  
    if (!userId) {
      console.error("User ID is missing in cookies!");
      return;
    }
  
    this.taskService.getTasks(+userId)
    .subscribe(
      (tasks) => {
        console.log("Fetched tasks:", tasks);
        this.tasks = tasks;
      },
      (error) => console.error("Error fetching tasks:", error)
    );
  }  

  //subscribe me next and error hai
  // next me poora logic aayega and error me login pe redirect karega
  

  toggleTask(task: any) {
    task.isCompleted = !task.isCompleted;
    const body = { id: task.id, isCompleted: task.isCompleted };

    this.taskService.toggleTask(task.id, body).subscribe(() => {
      this.loadTasks();
    });
  }

  // deleteTask(id: number) {
  //   this.taskService.deleteTask(id).subscribe(() => {
  //     this.loadTasks(); // Reload tasks after deletion
  //   });
  // }

  deleteTaskLocally(id: number) {
    this.tasks = this.tasks.filter((task) => task.id !== id);
  }

  editTask(task: any) {
    this.editTaskEvent.emit(task);
  }
}
