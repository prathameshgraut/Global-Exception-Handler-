package mapping.com.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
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
		ageValidation(employee);
		employeeRepo.save(employee);
	}


	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> listOfEmp = employeeRepo.findAll();
		if (listOfEmp.isEmpty()) {
			throw new EmployeeCustomException("Not Have Record", HttpStatus.NO_CONTENT);
		}
			return listOfEmp;
	}

	@Override
	public void delEmpById(int Id) {
		Optional<Employee> delEmp = employeeRepo.findById(Id);
		if (delEmp.isEmpty()) {
			throw new EmployeeCustomException("Invalid Id", HttpStatus.NOT_FOUND);
		} else {
			employeeRepo.deleteById(Id);

		}

	}

	@Override
	public List<Employee> getEmpById(int id) {
		Employee empListById = employeeRepo.findById(id)
				.orElseThrow(() -> new EmployeeCustomException("Invalid  ID", HttpStatus.NOT_FOUND));
		return (List<Employee>) empListById;
	}

	@Override
	public void delAllEmp() {
		List<Employee> EmpList = employeeRepo.findAll();
		if (EmpList.isEmpty()) {
			throw new EmployeeCustomException("Not have Any Record", HttpStatus.NOT_FOUND);
		}
		employeeRepo.deleteAll();
	}

	@Override
	public Employee updateEmp(int id, Employee employee) {
		if (employeeRepo.findById(id).isEmpty()) {
			throw new EmployeeCustomException("Invalid Id", HttpStatus.NOT_FOUND);
		}
		Employee empList = employeeRepo.findById(id).get();
		empList.setName(employee.getName());
		empList.setAddress(employee.getAddress());
		empList.setAge(employee.getAge());
		empList.setSalary(employee.getSalary());

		return employeeRepo.save(empList);

	}

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public Employee updateEmpPatch(int id, Employee employee) {
		if (employeeRepo.findById(id).isEmpty()) {
			throw new EmployeeCustomException("Invalid Id", HttpStatus.NOT_FOUND);
		}
		Employee emp = employeeRepo.findById(id).get();

		if (employee.getName() != null) {
			emp.setName(employee.getName());
		}
		if (employee.getAddress() != null) {
			emp.setAddress(employee.getAddress());
		}
		if (employee.getAge() != 0) {
			emp.setAge(employee.getAge());
		}
		if (employee.getSalary() != 0) {
			emp.setSalary(employee.getSalary());
		}

		return employeeRepo.save(emp);
	}
	
	
	
	/*Validations Methods
	 * */
	
	public void ageValidation(Employee employee) {
		if (employee.getAge() < 18) {
			throw new EmployeeCustomException("Not Allowed,(18+) Employee", HttpStatus.NOT_ACCEPTABLE);
		}
	}

}
