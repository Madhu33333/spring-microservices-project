import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sravya.controler.EmployeeNotFoundException;



@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
		public ResponseEntity<String> handleEmployeeNotFoundException(EmployeeNotFoundException ex) {
	        
	        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	    
	}
	/*
	 * @ExceptionHandler(Exception.class) public ResponseEntity<String>
	 * handleGenericException(Exception ex) { return new
	 * ResponseEntity<>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
	 * }
	 */
}
