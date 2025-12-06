package com.EmployeeDirectorySystem.controllor;

import com.EmployeeDirectorySystem.entity.Employee;
import com.EmployeeDirectorySystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
        return new ResponseEntity<>(employeeService.addNewEmployee(employee), HttpStatus.CREATED);
    }


    @GetMapping("/viewEmployee")
    public ResponseEntity<List<Employee>> getEmployeelist(@RequestParam String name) {
        return new ResponseEntity<>(employeeService.searchByName(name), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployeeSalary(@PathVariable int id, @RequestBody Employee employee) {
        return new ResponseEntity<>(employeeService.updateSalary(id, employee), HttpStatus.FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Employee> deleteById(@PathVariable int id) {
        return new ResponseEntity<>(employeeService.deleteById(id), HttpStatus.OK);
    }


}
