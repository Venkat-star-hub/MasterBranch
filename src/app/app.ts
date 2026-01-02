import { Component, signal } from '@angular/core';



import { EmployeeUploadComponent } from './components/employee-upload/employee-upload';
import { EmployeeListComponent } from './components/employee-list/employee-list.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    
    EmployeeUploadComponent,
    EmployeeListComponent,
    
  ],
  
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class AppComponent {
  protected readonly title = signal('employee-management-ui');
}
