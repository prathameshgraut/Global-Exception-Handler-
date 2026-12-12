package mapping.com.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import mapping.com.CustomException.EmployeeCustomException;
import mapping.com.Entity.Employee;
import mapping.com.Repository.EmployeeRepo;
import mapping.com.Service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepo employeeRepo;

	@Override
	public void saveEmployee(Employee employee) {

		if (employee.getAge() < 18) {
			throw new EmployeeCustomException("Not Allowed,(18+) Employee", HttpStatus.NOT_ACCEPTABLE);
		} else {
			employeeRepo.save(employee);
		}
	}

}
