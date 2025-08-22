package com.minhvd.ProductService.exception;

import com.minhvd.ProductService.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice // This annotation allows us to handle exceptions globally across all controllers
public class RestResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(ProductServiceCustomException.class)
    public ResponseEntity<ErrorResponse> handleProductServiceException(ProductServiceCustomException ex) {
        return new ResponseEntity<>(new ErrorResponse().builder().errorMessage(ex.getMessage())
                .errorCode(ex.getErrorCode()).build(), HttpStatus.NOT_FOUND);
    }
}
