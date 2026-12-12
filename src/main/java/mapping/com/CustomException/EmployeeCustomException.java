package mapping.com.CustomException;

import org.springframework.http.HttpStatus;

public class EmployeeCustomException extends RuntimeException{
	
	private String message;
	private HttpStatus httpStatus;
	
	public EmployeeCustomException(String message, HttpStatus httpStatus) {
		this.message = message;
		this.httpStatus = httpStatus;
	}
	
	public String getMessage() {
		return message;
	}
	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
	
	
}
