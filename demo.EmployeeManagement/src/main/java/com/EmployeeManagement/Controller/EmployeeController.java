package com.EmployeeManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EmployeeManagement.Dto.EmployeeDto;
import com.EmployeeManagement.Service.EmployeeService;
import com.EmployeeManagement.Utils.ReactiveResponse;

@RestController
@RequestMapping("/api/eureka/employee")
public class EmployeeController {
	@Autowired private EmployeeService employeeService;
	
	@PostMapping
	public ReactiveResponse addProducts(@RequestBody EmployeeDto employeeDto) {
		employeeService.addEmployee(employeeDto);
		return new ReactiveResponse("Employee has been added successfully.");
	}
	
	@PutMapping("/{id}")
	public ReactiveResponse updateEmployee(@PathVariable("id")int id ,@RequestBody EmployeeDto employeeDto) {
		employeeDto.setId(id);
		employeeService.updateEmployees(employeeDto);
		return new ReactiveResponse("Employee has been updated successfully.");
	}
	
	@GetMapping("/{id}")
	public ReactiveResponse findEmployeeById(@PathVariable("id")int id ) {
		ReactiveResponse response=new ReactiveResponse();
		EmployeeDto dto = employeeService.findEmployeeById(id);
		response.setData(dto);
		return response;
	}
	
	@GetMapping
	public ReactiveResponse getAllEmps() {
		ReactiveResponse response=new ReactiveResponse();
		List<EmployeeDto> listEmployeeDto = employeeService.findEmployees();
		response.setData(listEmployeeDto);
		return response;	
	}

}
