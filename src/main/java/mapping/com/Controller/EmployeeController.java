package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import mapping.com.Entity.Employee;
import mapping.com.Service.EmployeeService;

@RestController
@RequestMapping("emp/App")
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping("/addEmp")
	public ResponseEntity saveEmp(@RequestBody Employee employee) {
		employeeService.saveEmployee(employee);
		return new ResponseEntity("Saved Employee Successfully....",HttpStatus.CREATED);
	}
	
}
