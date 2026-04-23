package com.internal.chms.Exceptions;

public class ResourceNotFoundException extends RuntimeException{
    String resource;
    String resourceName;
    int resourceId;

    public ResourceNotFoundException(String resource, String resourceName, int resourceId){
        super(String.format("%s not found with %s: %d",resource,resourceName,resourceId));
        this.resource = resource;
        this.resourceName = resourceName;
        this.resourceId = resourceId;
    }

}
