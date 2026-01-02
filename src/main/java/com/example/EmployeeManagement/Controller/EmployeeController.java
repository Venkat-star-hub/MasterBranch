/*
package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.Repository.EmployeeRepository;
import com.example.EmployeeManagement.Service.ExcelUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private ExcelUploadService excelService;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws Exception {
        repository.saveAll(excelService.readExcel(file));
        return ResponseEntity.ok("Excel Uploaded Successfully");
    }
    @GetMapping
    public ResponseEntity<?> getAllEmployees() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {

        return excelService.getEmployeeById(id)
                .map(employee -> ResponseEntity.ok(employee))
                .orElse(ResponseEntity.notFound().build());
    }




}
*/


package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Repository.EmployeeRepository;
import com.example.EmployeeManagement.Service.ExcelUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private ExcelUploadService excelService;

    // 1️⃣ Upload Excel file
   /* @PostMapping("/upload")
    public ResponseEntity<String> uploadExcel(@RequestParam("file") MultipartFile file) throws Exception {
        repository.saveAll(excelService.readExcel(file));
        return ResponseEntity.ok("Excel Uploaded Successfully");
    }*/


    @PostMapping("/upload")
    public ResponseEntity<List<Employee>> upload(@RequestParam("file") MultipartFile file) throws Exception {
        // Save Excel data into DB and return the saved employees
        List<Employee> savedEmployees = excelService.saveAndReturnExcelData(file);
        return ResponseEntity.ok(savedEmployees);
    }
    // 2️⃣ Get all employees
    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = repository.findAll();
        return ResponseEntity.ok(employees);
    }

    // 3️⃣ Get employee by ID
    // Use /id/{id} to avoid conflicts with "/upload" or other paths
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {
        return excelService.getEmployeeById(id)
                .map(employee -> ResponseEntity.ok(employee))
                .orElse(ResponseEntity.notFound().build());
    }


}
