/*
package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Entity.ExperienceType;
import com.example.EmployeeManagement.Entity.SalaryType;
import com.example.EmployeeManagement.Repository.EmployeeRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExcelUploadService {


    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> readExcel(MultipartFile file) throws Exception {

        List<Employee> list = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        */
/*for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // skip header

            Employee e = new Employee();

            e.setName(getStringCellValue(row, 0));
            e.setDesignation(getStringCellValue(row, 1));
            e.setDepartment(getStringCellValue(row, 2));
            e.setDateOfJoining(getDateCellValue(row, 3));
            e.setSalaryType(getSalaryType(row, 4));
            e.setSalary(getNumericCellValue(row, 5));
            e.setMobileNumber(getStringCellValue(row, 6));
            e.setPreviousExperience(getExperienceType(row, 7));
            e.setPreviousSalary(getNumericCellValue(row, 8));
            e.setAadhaarNumber(getStringCellValue(row, 9));
            e.setResidentialAddress(getStringCellValue(row, 10));
            e.setPanNumber(getStringCellValue(row, 11));
            e.setPf(getBooleanCellValue(row, 12));
            e.setEsi(getBooleanCellValue(row, 13));
            e.setTermEnding(getDateCellValue(row, 14));

            // handle alert safely
            if (e.getDateOfJoining() != null && e.getTermEnding() != null) {
                e.setAlert11Months(
                        ChronoUnit.MONTHS.between(e.getDateOfJoining(), e.getTermEnding()) == 11
                );
            } else {
                e.setAlert11Months(false);
            }

            list.add(e);
        }*//*

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // skip header

            // Skip completely empty rows
            if (row == null || row.getCell(0) == null || row.getCell(0).getCellType() == CellType.BLANK) {
                continue;
            }

            Employee e = new Employee();

            e.setName(getStringCellValue(row, 0));
            e.setDesignation(getStringCellValue(row, 1));
            e.setDepartment(getStringCellValue(row, 2));
            e.setDateOfJoining(getDateCellValue(row, 3));
            e.setSalaryType(getSalaryType(row, 4));
            e.setSalary(getNumericCellValue(row, 5));
            e.setMobileNumber(getStringCellValue(row, 6));
            e.setPreviousExperience(getExperienceType(row, 7));
            e.setPreviousSalary(getNumericCellValue(row, 8));
            e.setAadhaarNumber(getStringCellValue(row, 9));
            e.setResidentialAddress(getStringCellValue(row, 10));
            e.setPanNumber(getStringCellValue(row, 11));
            e.setPf(getBooleanCellValue(row, 12));
            e.setEsi(getBooleanCellValue(row, 13));
            e.setTermEnding(getDateCellValue(row, 14));

            if (e.getDateOfJoining() != null && e.getTermEnding() != null) {
                e.setAlert11Months(
                        ChronoUnit.MONTHS.between(e.getDateOfJoining(), e.getTermEnding()) == 11
                );
            } else {
                e.setAlert11Months(false);
            }

            list.add(e);
        }


        workbook.close();
        return list;
    }

    package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Entity.ExperienceType;
import com.example.EmployeeManagement.Entity.SalaryType;
import com.example.EmployeeManagement.Repository.EmployeeRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExcelUploadService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> readExcel(MultipartFile file) throws Exception {
        List<Employee> employees = new ArrayList<>();

        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row

            // Skip empty rows or rows with empty first cell
            if (row == null || row.getCell(0) == null || row.getCell(0).getCellType() == CellType.BLANK) {
                continue;
            }

            Employee employee = new Employee();

            employee.setName(getStringCellValue(row, 0));
            employee.setDesignation(getStringCellValue(row, 1));
            employee.setDepartment(getStringCellValue(row, 2));
            employee.setDateOfJoining(getDateCellValue(row, 3));
            employee.setSalaryType(getSalaryType(row, 4));
            employee.setSalary(getNumericCellValue(row, 5));
            employee.setMobileNumber(getStringCellValue(row, 6));
            employee.setPreviousExperience(getExperienceType(row, 7));
            employee.setPreviousSalary(getNumericCellValue(row, 8));
            employee.setAadhaarNumber(getStringCellValue(row, 9));
            employee.setResidentialAddress(getStringCellValue(row, 10));
            employee.setPanNumber(getStringCellValue(row, 11));
            employee.setPf(getBooleanCellValue(row, 12));
            employee.setEsi(getBooleanCellValue(row, 13));
            employee.setTermEnding(getDateCellValue(row, 14));

            // Set alert if term ending is exactly 11 months after date of joining
            if (employee.getDateOfJoining() != null && employee.getTermEnding() != null) {
                employee.setAlert11Months(
                    ChronoUnit.MONTHS.between(employee.getDateOfJoining(), employee.getTermEnding()) == 11
                );
            } else {
                employee.setAlert11Months(false);
            }

            employees.add(employee);
        }

        workbook.close();
        return employees;
    }

    // Helper methods to safely read cell values
    private String getStringCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return "";
        if (cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue();
        } else if (cell.getCellType() == CellType.NUMERIC) {
            // For numeric cells (like mobile numbers stored as numbers), convert to string without decimals
            return String.valueOf((long)cell.getNumericCellValue());
        } else {
            return "";
        }
    }

    private BigDecimal getNumericCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return BigDecimal.ZERO;
        if (cell.getCellType() == CellType.NUMERIC) {
            return BigDecimal.valueOf(cell.getNumericCellValue());
        } else if (cell.getCellType() == CellType.STRING) {
            try {
                return new BigDecimal(cell.getStringCellValue());
            } catch (NumberFormatException e) {
                return BigDecimal.ZERO;
            }
        }
        return BigDecimal.ZERO;
    }

    private Boolean getBooleanCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return false;
        if (cell.getCellType() == CellType.BOOLEAN) {
            return cell.getBooleanCellValue();
        } else if (cell.getCellType() == CellType.STRING) {
            return Boolean.parseBoolean(cell.getStringCellValue());
        }
        return false;
    }

    private java.time.LocalDate getDateCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell != null && cell.getCellType() == CellType.NUMERIC
                && org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
            return cell.getLocalDateTimeCellValue().toLocalDate();
        }
        return null;
    }

    private SalaryType getSalaryType(Row row, int index) {
        String value = getStringCellValue(row, index);
        try {
            return (value.isEmpty()) ? null : SalaryType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private ExperienceType getExperienceType(Row row, int index) {
        String value = getStringCellValue(row, index);
        try {
            return (value.isEmpty()) ? null : ExperienceType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
}




    // Helper methods
    private String getStringCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        return (cell != null) ? cell.getStringCellValue() : "";
    }

    private BigDecimal getNumericCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        return (cell != null) ? BigDecimal.valueOf(cell.getNumericCellValue()) : BigDecimal.ZERO;
    }

    private Boolean getBooleanCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        return (cell != null) ? cell.getBooleanCellValue() : false;
    }

    private java.time.LocalDate getDateCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell != null && cell.getCellType() == CellType.NUMERIC
                && org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
            return cell.getLocalDateTimeCellValue().toLocalDate();
        }
        return null;
    }

    private SalaryType getSalaryType(Row row, int index) {
        String value = getStringCellValue(row, index);
        try {
            return (value.isEmpty()) ? null : SalaryType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private ExperienceType getExperienceType(Row row, int index) {
        String value = getStringCellValue(row, index);
        try {
            return (value.isEmpty()) ? null : ExperienceType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }


    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

}
*/
package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Entity.ExperienceType;
import com.example.EmployeeManagement.Entity.SalaryType;
import com.example.EmployeeManagement.Repository.EmployeeRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExcelUploadService {

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Reads Excel, saves employees in DB, and returns the saved list
     */
    public List<Employee> saveAndReturnExcelData(MultipartFile file) throws Exception {
        List<Employee> employees = readExcel(file);
        return employeeRepository.saveAll(employees);
    }

    /**
     * Reads Excel and converts rows to Employee objects
     */
    public List<Employee> readExcel(MultipartFile file) throws Exception {

        List<Employee> employees = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {

                // Skip header
                if (row.getRowNum() == 0) continue;

                // Skip empty rows
                if (row == null || row.getCell(0) == null) continue;

                String staffId = getStringCellValue(row, 0);

                // Mandatory validation
                if (staffId == null || staffId.trim().isEmpty()) {
                    throw new IllegalArgumentException(
                            "Staff ID is mandatory at row " + (row.getRowNum() + 1)
                    );
                }

                // Skip duplicate staff ID
                if (employeeRepository.existsByStaffId(staffId.trim())) {
                    continue;
                }

                Employee employee = new Employee();
                employee.setStaffId(staffId.trim());

                // Column mapping
                employee.setName(getStringCellValue(row, 1));
                employee.setDesignation(getStringCellValue(row, 2));
                employee.setDepartment(getStringCellValue(row, 3));
                employee.setDateOfJoining(getDateCellValue(row, 4));
                employee.setSalaryType(getSalaryType(row, 5));
                employee.setSalary(getNumericCellValue(row, 6));
                employee.setMobileNumber(getNumericStringCellValue(row, 7));
                employee.setPreviousExperience(getExperienceType(row, 8));
                employee.setPreviousSalary(getNumericCellValue(row, 9));
                employee.setAadhaarNumber(getNumericStringCellValue(row, 10));
                employee.setResidentialAddress(getStringCellValue(row, 11));
                employee.setPanNumber(getStringCellValue(row, 12));
                employee.setPf(getBooleanCellValue(row, 13));
                employee.setEsi(getBooleanCellValue(row, 14));
                employee.setTermEnding(getDateCellValue(row, 15));

                // 11-month alert logic
                if (employee.getDateOfJoining() != null && employee.getTermEnding() != null) {
                    employee.setAlert11Months(
                            ChronoUnit.MONTHS.between(
                                    employee.getDateOfJoining(),
                                    employee.getTermEnding()
                            ) == 11
                    );
                } else {
                    employee.setAlert11Months(false);
                }

                employees.add(employee);
            }
        }

        return employees;
    }

    // ================= Helper Methods =================

    private String getStringCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return "";
        if (cell.getCellType() == CellType.STRING)
            return cell.getStringCellValue().trim();
        if (cell.getCellType() == CellType.NUMERIC)
            return String.valueOf((long) cell.getNumericCellValue());
        return "";
    }

    private String getNumericStringCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return "";
        if (cell.getCellType() == CellType.NUMERIC)
            return String.valueOf((long) cell.getNumericCellValue());
        if (cell.getCellType() == CellType.STRING)
            return cell.getStringCellValue().trim();
        return "";
    }

    private BigDecimal getNumericCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return BigDecimal.ZERO;
        if (cell.getCellType() == CellType.NUMERIC)
            return BigDecimal.valueOf(cell.getNumericCellValue());
        if (cell.getCellType() == CellType.STRING) {
            try {
                return new BigDecimal(cell.getStringCellValue().trim());
            } catch (Exception e) {
                return BigDecimal.ZERO;
            }
        }
        return BigDecimal.ZERO;
    }

    private Boolean getBooleanCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return false;
        if (cell.getCellType() == CellType.BOOLEAN)
            return cell.getBooleanCellValue();
        if (cell.getCellType() == CellType.NUMERIC)
            return cell.getNumericCellValue() != 0;
        if (cell.getCellType() == CellType.STRING)
            return Boolean.parseBoolean(cell.getStringCellValue().trim());
        return false;
    }

    private LocalDate getDateCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return null;
        if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell))
            return cell.getLocalDateTimeCellValue().toLocalDate();
        if (cell.getCellType() == CellType.STRING) {
            try {
                return LocalDate.parse(cell.getStringCellValue().trim());
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    private SalaryType getSalaryType(Row row, int index) {
        String value = getStringCellValue(row, index);
        try {
            return value.isEmpty() ? null : SalaryType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private ExperienceType getExperienceType(Row row, int index) {
        String value = getStringCellValue(row, index);
        try {
            return value.isEmpty() ? null : ExperienceType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
}












