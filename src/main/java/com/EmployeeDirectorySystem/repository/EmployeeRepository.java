package com.EmployeeDirectorySystem.repository;

import com.EmployeeDirectorySystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    @Query(value = "Select * From Employee  where  name like concat('%' :name '%')", nativeQuery = true)
    List<Employee> findByName(@Param("name") String name);
}
