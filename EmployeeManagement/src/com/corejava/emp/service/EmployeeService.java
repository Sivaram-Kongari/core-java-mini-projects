package com.corejava.emp.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import com.corejava.emp.exception.EmployeeNotFoundException;
import com.corejava.emp.model.Employee;

public class EmployeeService {

	private List<Employee> employees = new ArrayList<>();
	private final String FILE_NAME = "employees.dat";

	public void addEmployee(Employee employee) {

		employees.add(employee);
		saveToEmployee();
	}
	public void updateEmployee(int id, String name, double salary, String department) throws EmployeeNotFoundException {

		Employee employee = fetchEmployeeById(id);
		employee.setName(name);
		employee.setSalary(salary);
		employee.setDepartment(department);
		saveToEmployee();
	}
	public void delteEmployeeById(int id) throws EmployeeNotFoundException {

		Employee employee = fetchEmployeeById(id);
		employees.remove(employee);
		saveToEmployee();
	}
	public Employee fetchEmployeeById(int id) throws EmployeeNotFoundException {

		for(Employee e : employees) {

			if(e.getId() == id) {

				return e;
			}
		}
		throw new EmployeeNotFoundException("Employee not found with the given id ");
	}
	public void getAllEmployees() {

		for(Employee e : employees) {

			System.out.println(e);
		}
	}

	public EmployeeService() {

		loadToFile();
	}
	private void saveToEmployee() {

		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

			oos.writeObject(employees);

		} catch (IOException e) {

			System.out.println("Error loading data");
		}
	}
	private void loadToFile() {

		File file = new File(FILE_NAME);
		if(!file.exists()) return;

		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {

			employees = (ArrayList<Employee>) ois.readObject();

		} catch (Exception e) {

			System.out.println("Error loading data");
		}

	}
}