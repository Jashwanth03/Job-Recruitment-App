package com.jobportal.backend.exceptions;


//We get 500 Internal Server Error --> BadRequestException (BUT Spring Boot doesn’t know how to convert it into an HTTP response)

//So we Create a Global Exception handler
// we get ---> 400 Bad Request Error Instead
public class GlobalExceptionHandler {
}
