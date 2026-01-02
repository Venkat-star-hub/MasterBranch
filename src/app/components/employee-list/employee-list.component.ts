// import { Component, OnInit } from '@angular/core';
// import { NgIf, NgForOf, NgClass } from '@angular/common';

// import { Employee} from '../../services/employee'; // ✅ Service
// import { empmodel } from '../../models/empmodel'; // ✅ Model
// //import { Employee } from '../../services/employee';

// import { CommonModule } from '@angular/common';

// @Component({
//   selector: 'app-employee-list',
//   standalone: true,
//   imports: [NgIf, NgForOf, NgClass,CommonModule],
//   templateUrl: './employee-list.component.html',
//   styleUrls: ['./employee-list.component.css']
// })
// export class EmployeeListComponent implements OnInit {

//   employees: empmodel[] = [];
//   loading = true;

//   constructor(private employeeSer: Employee) {} // ✅ Use service

//   ngOnInit(): void {
//     this.loadEmployees();
//   }

//   loadEmployees(): void {
//     this.employeeSer.getAllEmployees().subscribe({
//       next: (data: empmodel[]) => { // ✅ Correct type
//         this.employees = data;
//         this.loading = false;
//       },
//       error: (err: any) => {
//         console.error('Error loading employees', err);
//         this.loading = false;
//       }
//     });
//   }
// }

import { Component, OnInit } from '@angular/core';
import { NgIf, NgForOf, NgClass } from '@angular/common';
import { Employee } from '../../services/employee'; // Your service
import { empmodel } from '../../models/empmodel'; // Your model
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-employee-list',
  standalone: true,
  imports: [NgIf, NgForOf, NgClass, CommonModule,FormsModule],
  templateUrl: './employee-list.component.html',
  styleUrls: ['./employee-list.component.css']
})
export class EmployeeListComponent implements OnInit {

  employees: empmodel[] = [];
  filteredEmployees: empmodel[] = []; // ✅ filtered list
  loading = true;
  searchId: string = ''; // ✅ user input for search
isMatch(emp: empmodel): boolean {
  return this.searchId.trim() !== '' && emp.id.toString() === this.searchId.trim();
}


  constructor(private employeeSer: Employee) {}

  ngOnInit(): void {
    this.loadEmployees();
  }

  loadEmployees(): void {
    this.employeeSer.getAllEmployees().subscribe({
      next: (data: empmodel[]) => {
        this.employees = data;
        this.filteredEmployees = data; // initially all employees
        this.loading = false;
      },
      error: (err: any) => {
        console.error('Error loading employees', err);
        this.loading = false;
      }
    });
  }

  // ✅ Filter by ID
  searchById(): void {
    const id = this.searchId.trim();
    if (id === '') {
      this.filteredEmployees = this.employees; // show all if search is empty
    } else {
      this.filteredEmployees = this.employees.filter(emp => emp.id.toString() === id);
    }
  }
}






