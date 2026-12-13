package mapping.com.Service;

import java.util.List;

import mapping.com.Entity.Employee;

public interface EmployeeService {
	
	void saveEmployee(Employee employee);
	
	List<Employee> getAllEmployee();
	
	public Employee updateEmp(int id,Employee employee);
	
	public Employee updateEmpPatch(int id,Employee employee);

	public List<Employee> getEmpById(int id );
	
	public void delEmpById(int Id);
	public void delAllEmp();
}
