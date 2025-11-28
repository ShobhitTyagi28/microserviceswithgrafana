package com.EmployeeManagement.Service;

import java.util.List;

import com.EmployeeManagement.Dto.EmployeeDto;


public interface EmployeeService {

	void addEmployee(EmployeeDto employeeDto);

	void updateEmployees(EmployeeDto employeeDto);

	EmployeeDto findEmployeeById(int id);

	List<EmployeeDto> findEmployees();

}
