package com.EmployeeManagement.Dto;


import com.EmployeeManagement.Dao.DaoEmployee;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDto {
	
	private int id;
    private String empName;
    private String address;
    private double salary;
    private String companyName;
    
	public DaoEmployee copyEmpDtoToDao(DaoEmployee daoEmployee) {
		daoEmployee.setEmpName(this.getEmpName());
		daoEmployee.setAddress(this.getAddress());
		daoEmployee.setSalary(this.getSalary());
		daoEmployee.setCompanyName(this.getCompanyName());
		return daoEmployee;
	}


}
