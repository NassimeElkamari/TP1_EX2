package com.example.bankservice.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ResponseDtoCompte {
    private Integer id ;
    private String nom ;
    private String tel ;
    private Double solde ;
}
