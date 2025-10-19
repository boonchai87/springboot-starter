package com.example.demo.exception;

import com.example.demo.dto.output.ErrorResponse;
import com.example.demo.model.ErrorLog;
import com.example.demo.repository.ErrorLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final ErrorLogRepository repo;
    public GlobalExceptionHandler(ErrorLogRepository r){
        this.repo=r;
    }
//    @ExceptionHandler(MyCustomException.class)
//    public ResponseEntity<ErrorResponse> handleMyCustomException(MyCustomException ex) {
//        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
//        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
//    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(HttpServletRequest req,RuntimeException ex) {

        ErrorLog log = new ErrorLog();
        log.setPath(req.getRequestURI());
        log.setMethod(req.getMethod());
        log.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        String message = ex.getMessage();
        if( message.length()>4000)
            message = message.substring(0,3999);
        System.out.println(message.length());
        log.setMessage(message);
        StringWriter sw = new StringWriter(); ex.printStackTrace(new PrintWriter(sw));
        String stacktrace = sw.toString();
        if( stacktrace.length()>8000)
            stacktrace = stacktrace.substring(0,7999);
        System.out.println(stacktrace.length());
        log.setStacktrace(stacktrace);
        repo.save(log);

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
        return ResponseEntity.status(500).body(errorResponse);

        //return ResponseEntity.status(500).body(Collections.singletonMap("error","Internal Server Error"));
    }

    @ExceptionHandler(CustomException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public CustomException handleCustomException(CustomException ce) {
        return ce;
    }


//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<?> handle(HttpServletRequest req, Exception ex){
//        ErrorLog log = new ErrorLog();
//        log.setPath(req.getRequestURI());
//        log.setMethod(req.getMethod());
//        log.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
//        log.setMessage(ex.getMessage());
//        StringWriter sw = new StringWriter(); ex.printStackTrace(new PrintWriter(sw));
//        log.setStacktrace(sw.toString());
//        repo.save(log);
//        return ResponseEntity.status(500).body(Collections.singletonMap("error","Internal Server Error"));
//    }
}
