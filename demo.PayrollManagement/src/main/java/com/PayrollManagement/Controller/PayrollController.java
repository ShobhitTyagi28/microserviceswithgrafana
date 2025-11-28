package com.PayrollManagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.PayrollManagement.Dto.EmployeeDto;
import com.PayrollManagement.Utils.EmployeeClient;
import com.PayrollManagement.Utils.ReactiveResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping
public class PayrollController {

	@Autowired
    private EmployeeClient employeeClient;
	@Autowired RestTemplate restTemplate ;

    @GetMapping("/{employeeId}")
    public String getSalaryDetails(@PathVariable int employeeId) {
    	ReactiveResponse response = employeeClient.getEmployeeById(employeeId);
    	ObjectMapper  objectMapper  = new ObjectMapper ();
    	EmployeeDto emp = objectMapper.convertValue(response.getData(), EmployeeDto.class);
    	
        return "Salary processed for " + emp.getEmpName()+
               " amount " + emp.getSalary();
    }
    
    // by rest template
    @GetMapping("/rest/{employeeId}")
    public String getSalaryDetailsByRest(@PathVariable int employeeId) {
    	ReactiveResponse response = restTemplate.getForObject("http://employee-service/api/eureka/employee/" + employeeId, ReactiveResponse.class);
    	ObjectMapper  objectMapper  = new ObjectMapper ();
    	EmployeeDto emp = objectMapper.convertValue(response.getData(), EmployeeDto.class);
        return "Salary processed for " + emp.getEmpName()+
               " amount " + emp.getSalary();
    }
    
    
    
}
