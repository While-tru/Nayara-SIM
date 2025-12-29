package com.portal.employeeportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portal.employeeportal.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // to fetch one employee by emp_id
    Employee findByEmpId(Integer empId);
}

