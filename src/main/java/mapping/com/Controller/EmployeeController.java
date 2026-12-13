package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import mapping.com.Entity.Employee;
import mapping.com.Repository.EmployeeRepo;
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
	
	
	@DeleteMapping("DelId/{Id}")
	public ResponseEntity delidByEmp(@PathVariable int Id) {
		employeeService.delEmpById(Id);
		return new ResponseEntity("Deleted Id",HttpStatus.OK);
	}
	
	
	@GetMapping("getEmpId/{Id}")
	public ResponseEntity finidByIdEmp(@PathVariable int Id){
		
		return new ResponseEntity(employeeService.getEmpById(Id),HttpStatus.OK);
	}
	
	@DeleteMapping("delAll")
	public ResponseEntity delAllEmp() {
		employeeService.delAllEmp();
		return new ResponseEntity("Deleted All Employee....",HttpStatus.OK);
	}
	
	
	@PutMapping("putEmp/{id}")
	public ResponseEntity updateEmployee(@PathVariable int id,@RequestBody Employee employee) {
		return new ResponseEntity(employeeService.updateEmp(id,employee),HttpStatus.ACCEPTED);
	}
	
	@GetMapping("getAll")
	public ResponseEntity getAllEmp() {
		return new ResponseEntity(employeeService.getAllEmployee(),HttpStatus.OK);
	}
	
	@PatchMapping("patchEmp/{id}")
	public ResponseEntity updateSpecificDataOfEmp(@RequestBody Employee employee,@PathVariable int id) {
		return new ResponseEntity(employeeService.updateEmpPatch(id, employee),HttpStatus.OK);
	}
	
}
