package com.EmployeeDirectorySystem.serviceImpl;

import com.EmployeeDirectorySystem.entity.Employee;
import com.EmployeeDirectorySystem.repository.EmployeeRepository;
import com.EmployeeDirectorySystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public Employee addNewEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> searchByName(String name) {
        return employeeRepository.findByName(name);
    }

    @Override
    public Employee updateSalary(int id, Employee employee) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Wrong Id"));
        return employeeRepository.save(emp);
    }

    @Override
    public Employee deleteById(int id) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Wrong Input"));
        employeeRepository.delete(emp);
        return emp;
    }
}
