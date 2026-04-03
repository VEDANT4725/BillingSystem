package com.indore.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message){
        super(message);
    }

    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue){
        super("resource not found with: " +resourceName +  fieldName + fieldValue );
    }
}
