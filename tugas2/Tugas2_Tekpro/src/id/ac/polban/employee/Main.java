package id.ac.polban.employee;

import id.ac.polban.employee.model.*;
import id.ac.polban.employee.service.EmployeeService;

public class Main {
    public static void main(String[] args) {
      
        Department itDept = new Department("IT Department");
        EmploymentType fullTime = new EmploymentType("Full-Time");

        Employee emp1 = new Employee(101, "Budi", itDept, fullTime, 5000000);
        Employee emp2 = new Employee(102, "Siti", itDept, fullTime, 6000000);

        EmployeeService service = new EmployeeService();
        service.addEmployee(emp1);
        service.addEmployee(emp2);

        System.out.println("Total Karyawan Terdaftar: " + Employee.getTotalEmployees());

        System.out.println("Gaji awal Budi: " + service.getEmployee(101).getSalary());
        service.raiseSalary(101, 10); 
        System.out.println("Gaji Budi setelah naik 10%: " + service.getEmployee(101).getSalary());
    }
}