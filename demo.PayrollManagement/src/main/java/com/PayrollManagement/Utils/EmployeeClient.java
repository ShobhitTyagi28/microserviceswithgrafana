package com.PayrollManagement.Utils;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.PayrollManagement.Dto.EmployeeDto;

@FeignClient(name = "employee-service")
public interface EmployeeClient {
	
	@GetMapping("/api/eureka/employee/{id}")
	ReactiveResponse getEmployeeById(@PathVariable("id") int id);


}
