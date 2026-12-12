package mapping.com.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapping.com.Entity.Employee;
import mapping.com.Repository.EmployeeRepo;
import mapping.com.Service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	EmployeeRepo employeeRepo;
	
	@Override
	public void saveEmployee(Employee employee) {
		employeeRepo.save(employee);
	}

}
