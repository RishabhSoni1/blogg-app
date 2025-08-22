package com.example.blogapp.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException{
    private String fieldName;
    private Integer fieldValue;

    public ResourceNotFoundException(String fieldName, Integer fieldValue) {
        super(String.format("%s not found %s",fieldName,fieldValue));
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}
