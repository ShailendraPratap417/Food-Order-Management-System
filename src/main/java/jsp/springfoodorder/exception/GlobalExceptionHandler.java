package jsp.springfoodorder.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jsp.springfoodorder.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoDataFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleNoDataFound(NoDataFoundException ex) {

        ResponseStructure<String> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.NOT_FOUND.value());
        res.setMessage(ex.getMessage());
        res.setData("No data found");

        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }
}