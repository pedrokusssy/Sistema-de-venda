package com.sistemaVenda.domain.common.exceptions;
public class DomainException extends Exception {
    public DomainException (String message){
        super(message);
    }

    /* 
    public static void When(boolean hasError, String errorMessage){
        if(hasError){
            throw new DomainException(errorMessage);
        }
    }*/
    
}
