package com.acme.common;

import com.acme.exceptions.AuthBadRequestException;
import com.mongodb.MongoConfigurationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

@RestController
public class GlobalExceptionHandler {
    @ExceptionHandler(AuthBadRequestException.class)
    public ResponseEntity<String> handleLoginBadRequest(AuthBadRequestException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<String> handleHttpClientError(HttpClientErrorException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<?> handleForeignNotFound(HttpClientErrorException.NotFound ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(MongoConfigurationException.class)
    public ResponseEntity<?> handleMongoConfigurationException(MongoConfigurationException ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("This is Database Configurations Issues: \n"+ex.getMessage());
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<?> handleRestClientException(RestClientException ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }
}
