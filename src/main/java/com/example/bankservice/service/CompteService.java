package com.example.bankservice.service;

import com.example.bankservice.dto.RequestDtoCompte;
import com.example.bankservice.dto.ResponseDtoCompte;
import com.example.bankservice.entitie.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteService{

    public ResponseDtoCompte Add_Compte(RequestDtoCompte requestDtoCompte);
    public List<ResponseDtoCompte> GetAllComptes();
    public ResponseDtoCompte GetCompteById(Integer id);
    public ResponseDtoCompte UpdateCompte(Integer id , RequestDtoCompte requestDtoCompte);
    public void DeleteCompteById(Integer id);
    public ResponseDtoCompte Crediter(Integer id , Double e);
    public ResponseDtoCompte Debiter(Integer id , Double e);

}
