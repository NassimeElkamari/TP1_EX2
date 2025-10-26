package com.example.bankservice.mappers;

import com.example.bankservice.dto.RequestDtoCompte;
import com.example.bankservice.dto.ResponseDtoCompte;
import com.example.bankservice.entitie.Compte;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {

    public Compte DTO_to_Entity(RequestDtoCompte requestDtoCompte){
        Compte compte = new Compte();

        BeanUtils.copyProperties(requestDtoCompte,compte);
        return compte;
    }

    public ResponseDtoCompte Entity_to_DTO(Compte compte){
        ResponseDtoCompte responseDtoCompte = new ResponseDtoCompte();
        BeanUtils.copyProperties(compte,responseDtoCompte);
        return responseDtoCompte;
    }

}
