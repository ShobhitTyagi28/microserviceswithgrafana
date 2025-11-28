package com.EmployeeManagement.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EmployeeManagement.Dao.DaoEmployee;
import com.EmployeeManagement.Dto.EmployeeDto;
import com.EmployeeManagement.Repo.EmployeeRepo;


@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired private EmployeeRepo employeeRepo;
	
	@Override
	public void addEmployee(EmployeeDto dto) {
			DaoEmployee daoEmp = dto.copyEmpDtoToDao(new DaoEmployee());
			employeeRepo.save(daoEmp);
		
	}

	@Override
	public void updateEmployees(EmployeeDto dto) {
		DaoEmployee dao =  employeeRepo.getEmployeeById(dto.getId());
		 if(dao != null) {
			 DaoEmployee daoEmp= dto.copyEmpDtoToDao(dao);
			 employeeRepo.save(daoEmp);
		 }
	}

	@Override
	public EmployeeDto findEmployeeById(int id) {
		EmployeeDto employeeDto = new EmployeeDto();
		DaoEmployee dao =  employeeRepo.getEmployeeById(id);
		 if(dao != null) {
			 employeeDto.setId(dao.getId());
			 employeeDto.setEmpName(dao.getEmpName());
			 employeeDto.setAddress(dao.getAddress());
			 employeeDto.setSalary(dao.getSalary());
			 employeeDto.setCompanyName(dao.getCompanyName());
		 }
		return employeeDto;
	}

	@Override
	public List<EmployeeDto> findEmployees() {
		List<EmployeeDto> listProductDto = new ArrayList<EmployeeDto>();
		 List<DaoEmployee> listDao =  employeeRepo.getAllEmployees();
		 for (DaoEmployee dao : listDao) {
			 EmployeeDto employeeDto = new EmployeeDto();
			 employeeDto.setId(dao.getId());
			 employeeDto.setEmpName(dao.getEmpName());
			 employeeDto.setAddress(dao.getAddress());
			 employeeDto.setSalary(dao.getSalary());
			 employeeDto.setCompanyName(dao.getCompanyName());
			 listProductDto.add(employeeDto);
		}
		return listProductDto;
	}

}
