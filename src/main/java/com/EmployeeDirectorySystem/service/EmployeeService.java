package com.EmployeeDirectorySystem.service;

import com.EmployeeDirectorySystem.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee addNewEmployee(Employee employee);

    List<Employee> searchByName(String name);

    Employee updateSalary(int id, Employee employee);

    Employee deleteById(int id);


}
