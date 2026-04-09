package com.hotel.Hotel_Booking_App.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> nf(ResourceNotFoundException ex){ return build(HttpStatus.NOT_FOUND, ex.getMessage()); }
    @ExceptionHandler(BookingConflictException.class)
    public ResponseEntity<?> cf(BookingConflictException ex){ return build(HttpStatus.CONFLICT, ex.getMessage()); }
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<?> api(ApiException ex){ return build(HttpStatus.BAD_REQUEST, ex.getMessage()); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> val(MethodArgumentNotValidException ex){
        Map<String,Object> body=base(HttpStatus.BAD_REQUEST,"Validation failed");
        Map<String,String> errors=new HashMap<>();
        for(FieldError e:ex.getBindingResult().getFieldErrors()){ errors.put(e.getField(), e.getDefaultMessage()); }
        body.put("errors",errors); return ResponseEntity.badRequest().body(body);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> generic(Exception ex){ return build(HttpStatus.INTERNAL_SERVER_ERROR,"Internal server error"); }
    private ResponseEntity<?> build(HttpStatus s,String m){ return ResponseEntity.status(s).body(base(s,m)); }
    private Map<String,Object> base(HttpStatus s,String m){ var b=new HashMap<String,Object>(); b.put("timestamp", Instant.now().toString()); b.put("status",s.value()); b.put("error",s.getReasonPhrase()); b.put("message",m); return b; }
}
