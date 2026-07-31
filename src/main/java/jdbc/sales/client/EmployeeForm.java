package jdbc.sales.client;

import jdbc.sales.entities.Employee;

import java.util.Scanner;

public class EmployeeForm {
    private  final Scanner sc;

    public EmployeeForm(Scanner sc) {
        this.sc = sc;
    }

    public int getId(){
        int id;
        System.out.println("Enter Employee ID: ");
        id = Integer.parseInt(sc.nextLine());
        return id;
    }

    public Employee getEmployee(){
        Employee employee = new Employee();

        System.out.println("Enter Employee Last Name: ");
        employee.setLastName(sc.nextLine());
        System.out.println("Enter Employee First Name: ");
        employee.setFirstName(sc.nextLine());
        System.out.println("Enter Employee Birth Date: ");
        employee.setBirthdate(sc.nextLine());
        System.out.println("Enter Supervisor ID: ");
        employee.setSupervisor(sc.nextInt());
        return employee;
    }

}
