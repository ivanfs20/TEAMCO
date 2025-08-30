package com.codi.core.exceptions.controllersadevice.d;

import com.codi.core.exceptions.Conflict;
import com.codi.core.exceptions.NotFound;
import com.codi.core.exceptions.Unauthorized;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionsRestController {

    @ExceptionHandler(NotFound.class)
    public ResponseEntity<?> notFound(NotFound e){
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(Conflict.class)
    public ResponseEntity<?> conflict(Conflict e){
        return ResponseEntity.status(409).body(e.getMessage());
    }

    @ExceptionHandler(Unauthorized.class)
    public ResponseEntity<?> unauthorized(Unauthorized e){
        return ResponseEntity.status(401).body(e.getMessage());
    }

}
