package mapping.com.GlobalException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import mapping.com.CustomException.EmployeeCustomException;

@RestControllerAdvice
public class GlobalException {
	
	
	@ExceptionHandler(EmployeeCustomException.class)
	public ResponseEntity<String> getEmployeeCustomException(EmployeeCustomException employeeCustomException) {
		return new ResponseEntity<String>(employeeCustomException.getMessage(),employeeCustomException.getHttpStatus());
	}
	
	
	

}
