// import { Component } from '@angular/core';
// import { CommonModule } from '@angular/common';
// import { FormsModule } from '@angular/forms';
// import { Employee } from '../../services/employee';

// @Component({
//   selector: 'app-employee-upload',
//   standalone: true,               // important
//   imports: [CommonModule, FormsModule],
//   templateUrl: './employee-upload.html',
//   styleUrls: ['./employee-upload.css'],
// })
// export class EmployeeUploadComponent {
//   selectedFile!: File;
//   message = '';

//   constructor(private employeeService: Employee) {}

//   onFileSelected(event: any) {
//     this.selectedFile = event.target.files[0];
//   }

//   // uploadFile() {
//   //   if (!this.selectedFile) {
//   //     this.message = 'Please select an Excel file';
//   //     return;
//   //   }

//   //   this.employeeService.uploadExcel(this.selectedFile).subscribe({
//   //  //   next: (res) => (this.message = res) || 'File uploaded successfully',
//   //   next: (res) => {
//   //     this.message = res ? res : 'File uploaded successfully';
//   //   },
//   //     error: (err) => {
//   //       this.message = 'Upload failed!';
//   //       console.error(err);
//   //     },
//   //   });
//   // }

// uploadFile() {
//   if (!this.selectedFile) {
//     this.message = 'Please select an Excel file';
//     return;
//   }

//   this.employeeService.uploadExcel(this.selectedFile).subscribe({
//     next: (res) => {
//       this.message = res ? res : 'File uploaded successfully';
//     },
//     error: (err) => {
//       this.message = 'Upload failed!';
//       console.error(err);
//     },
//   });
// }


// }
import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-employee-upload',
  standalone: true,
  templateUrl: './employee-upload.html',
  styleUrls: ['./employee-upload.css']
})
export class EmployeeUploadComponent {

  selectedFile: File | null = null;
  message = '';

  constructor(private http: HttpClient) {}

  // File selection
  onFileSelected(event: any): void {
    const file = event.target.files[0];

    if (!file) {
      this.message = 'No file selected';
      return;
    }

    this.selectedFile = file;
    this.message = `Selected file: ${file.name}`;
  }

  // Upload file
  uploadFile(): void {
    if (!this.selectedFile) {
      this.message = 'Please select an Excel file first';
      return;
    }

    const formData = new FormData();
    formData.append('file', this.selectedFile);

    this.http.post('http://localhost:8080/api/employees/upload', formData)
      .subscribe({
        next: () => {
          this.message = 'Excel uploaded successfully ✅';
        },
        error: (err) => {
          console.error(err);
          this.message = 'Upload failed ❌';
        }
      });
  }
}
