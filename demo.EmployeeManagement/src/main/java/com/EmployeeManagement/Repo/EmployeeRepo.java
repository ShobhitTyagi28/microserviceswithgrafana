package com.EmployeeManagement.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.EmployeeManagement.Dao.DaoEmployee;

@Repository
public interface EmployeeRepo extends JpaRepository<DaoEmployee, Integer> {
	
	@Query("Select c from DaoEmployee c where c.id=?1")
	public DaoEmployee getEmployeeById(int id);
	
	@Query("Select c from DaoEmployee c")
	public List<DaoEmployee> getAllEmployees();

}
