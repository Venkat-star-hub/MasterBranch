package com.example.EmployeeManagement.Entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "employee",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "staff_id")
        }
)
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "staff_id", nullable = false, unique = true)
    private String staffId;
    private String name;
    private String designation;
    private String department;

    private LocalDate dateOfJoining;

    @Enumerated(EnumType.STRING)
    private SalaryType salaryType;

    private BigDecimal salary;
    private String mobileNumber;

    @Enumerated(EnumType.STRING)
    private ExperienceType previousExperience;


    private BigDecimal previousSalary;
    private String aadhaarNumber;
    private String residentialAddress;
    private String panNumber;

    private boolean pf;
    private boolean esi;

    private LocalDate termEnding;
    private boolean alert11Months;

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public SalaryType getSalaryType() {
        return salaryType;
    }

    public void setSalaryType(SalaryType salaryType) {
        this.salaryType = salaryType;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public ExperienceType getPreviousExperience() {
        return previousExperience;
    }

    public void setPreviousExperience(ExperienceType previousExperience) {
        this.previousExperience = previousExperience;
    }

    public BigDecimal getPreviousSalary() {
        return previousSalary;
    }

    public void setPreviousSalary(BigDecimal previousSalary) {
        this.previousSalary = previousSalary;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    public String getResidentialAddress() {
        return residentialAddress;
    }

    public void setResidentialAddress(String residentialAddress) {
        this.residentialAddress = residentialAddress;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public boolean isPf() {
        return pf;
    }

    public void setPf(boolean pf) {
        this.pf = pf;
    }

    public boolean isEsi() {
        return esi;
    }

    public void setEsi(boolean esi) {
        this.esi = esi;
    }

    public LocalDate getTermEnding() {
        return termEnding;
    }

    public void setTermEnding(LocalDate termEnding) {
        this.termEnding = termEnding;
    }

    public boolean isAlert11Months() {
        return alert11Months;
    }

    public void setAlert11Months(boolean alert11Months) {
        this.alert11Months = alert11Months;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    // GETTERS & SETTERS (Generate using IDE)
}
