package com.corejava.emp;

import java.util.Scanner;
import com.corejava.emp.exception.EmployeeNotFoundException;
import com.corejava.emp.model.Employee;
import com.corejava.emp.service.EmployeeService;

public class MainEmp {

	public static void main(String[] args) throws EmployeeNotFoundException {

		Scanner sc = new Scanner(System.in);
		EmployeeService employeeService = new EmployeeService();

		while(true) {

			System.out.println("\n--- Employee Management System ---");
			System.out.println("1. Add Employee");
			System.out.println("2. Update Employee");
			System.out.println("3. Delete Employee");
			System.out.println("4. Search by Id");
			System.out.println("5. List All Employees");
			System.out.println("6. Exit");

			System.out.println("Enter choice : ");
			int choice = sc.nextInt();

			switch(choice) {

			case 1:
				System.out.println("Enter id : ");
				int id = sc.nextInt();
				System.out.println("Enter name : ");
				String name = sc.next();
				System.out.println("Enter salary : ");
				double salary = sc.nextDouble();
				System.out.println("Enter department : ");
				String department = sc.next();

				employeeService.addEmployee(new Employee(id, name, salary, department));
				System.out.println("Student added successfully");
				break;

			case 2:
				System.out.println("Enter id : ");
				int empId = sc.nextInt();
				System.out.println("Enter name : ");
				String ename = sc.next();
				System.out.println("Enter salary : ");
				double empSalary = sc.nextDouble();
				System.out.println("Enter department : ");
				String dept = sc.next();

				employeeService.updateEmployee(empId, ename, empSalary, dept);
				System.out.println("Employee updated successfully");
				break;

			case 3:
				System.out.println("Enter id to delete the employee : ");
				int eid = sc.nextInt();
				employeeService.delteEmployeeById(eid);
				System.out.println("Employee deleted successfully");
				break;

			case 4:
				System.out.println("Enter id to fetch the employee : ");
				int fetchId = sc.nextInt();
				Employee fetchEmployeeById = employeeService.fetchEmployeeById(fetchId);
				System.out.println(fetchEmployeeById);
				break;

			case 5:
				employeeService.getAllEmployees();
				break;

			case 6:
				System.out.println("Exiting..");
				System.exit(0);

			default : System.out.println("Invalid choice....!");

			}
		}
	}
}