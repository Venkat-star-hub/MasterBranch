import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { empmodel } from '../models/empmodel';

@Injectable({
  providedIn: 'root'
})
export class Employee {

  private baseUrl = 'http://localhost:8080/api/employees';

  constructor(private http: HttpClient) {}

  uploadExcel(file: File): Observable<any> {
    const formData = new FormData();
    formData.append('file', file);

    return this.http.post(`${this.baseUrl}/upload`, formData, {
      responseType: 'text'
    });
  }

   getAllEmployees(): Observable<empmodel[]> {
    return this.http.get<empmodel[]>(`${this.baseUrl}/all`);
  }


  getEmployeeById(id: number): Observable<empmodel> {
    return this.http.get<empmodel>(`${this.baseUrl}/${id}`);
  }
}
