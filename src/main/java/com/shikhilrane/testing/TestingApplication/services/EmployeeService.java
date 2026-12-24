package com.shikhilrane.testing.TestingApplication.services;

import com.shikhilrane.testing.TestingApplication.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    EmployeeDto getEmployeeById(Long id);

    EmployeeDto createNewEmployee(EmployeeDto employeeDto);

    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    void deleteEmployee(Long id);

    EmployeeDto patchEmployee(Long id, EmployeeDto employeeDto);

    List<EmployeeDto> getAllEmployees();
}