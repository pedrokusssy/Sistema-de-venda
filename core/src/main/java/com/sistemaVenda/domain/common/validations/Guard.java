package com.sistemaVenda.domain.common.validations;

import java.util.UUID;

import com.sistemaVenda.domain.common.exceptions.DomainException;

public  class Guard {

    public static void AgainsEmptyUUID(UUID id, String paramName){
        if(id==null){
          //  throw  new DomainException(paramName.concat("não pode ser UUID. Empty."));
        }
    }

}
