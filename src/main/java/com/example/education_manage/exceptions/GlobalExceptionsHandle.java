package com.example.education_manage.exceptions;

import com.example.education_manage.helper.DataResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Objects;

@ControllerAdvice
public class GlobalExceptionsHandle {
    @ExceptionHandler(value = Exception.class)
    ResponseEntity<DataResponse> handlingRuntimeException(RuntimeException exception){
        DataResponse<String> responseHelper = new DataResponse<>();
        responseHelper.setCode(ErrorCode.UNCATEGORIZED_EXCEPTION.getCode());
        responseHelper.setMessage(ErrorCode.UNCATEGORIZED_EXCEPTION.getMessage());

        return ResponseEntity.badRequest().body(responseHelper);
    }

    @ExceptionHandler(value = RuntimeException.class)
    ResponseEntity<DataResponse> handlingAppException(AppExceptions exception){
        ErrorCode errorCode = exception.getErrorCode();
        DataResponse<String> responseHelper = new DataResponse<>();
        responseHelper.setCode(errorCode.getCode());
        responseHelper.setMessage(errorCode.getMessage());

        return ResponseEntity.badRequest().body(responseHelper);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<String> handlingValidException(MethodArgumentNotValidException exception){
        return ResponseEntity.badRequest().body(Objects.requireNonNull(exception.getFieldError()).getDefaultMessage());
    }
}
