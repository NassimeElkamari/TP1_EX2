package com.example.bankservice.service;

import com.example.bankservice.dto.RequestDtoCompte;
import com.example.bankservice.dto.ResponseDtoCompte;
import com.example.bankservice.entitie.Compte;
import com.example.bankservice.mappers.CompteMapper;
import com.example.bankservice.repository.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CompteServiceImpl implements CompteService {

    private CompteRepository compteRepository;
    private CompteMapper  compteMapper;

    public CompteServiceImpl(CompteRepository compteRepository, CompteMapper compteMapper) {
        this.compteRepository = compteRepository;
        this.compteMapper = compteMapper;
    }

    @Override
    public ResponseDtoCompte Add_Compte(RequestDtoCompte requestDtoCompte) {
        Compte compte = compteMapper.DTO_to_Entity(requestDtoCompte);
        Compte saved_compte = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved_compte);
    }

    @Override
    public List<ResponseDtoCompte> GetAllComptes() {
        List<Compte> comptes = compteRepository.findAll();
        List<ResponseDtoCompte> comptesDto = new ArrayList<>();
        for (Compte compte : comptes) {
            comptesDto.add(compteMapper.Entity_to_DTO(compte));
        }
        return comptesDto;
    }

    @Override
    public ResponseDtoCompte GetCompteById(Integer id) {
        Compte compte = compteRepository.findById(id).orElse(null);
        return compteMapper.Entity_to_DTO(compte);
    }

    @Override
    public ResponseDtoCompte UpdateCompte(Integer id, RequestDtoCompte requestDtoCompte) {
        Compte new_compte = compteMapper.DTO_to_Entity(requestDtoCompte);
        Compte compte = compteRepository.findById(id).orElseThrow();
        if(new_compte.getNom() != null) compte.setNom(new_compte.getNom());
        if(new_compte.getTel() != null) compte.setTel(new_compte.getTel());
        if(new_compte.getSolde() != null) compte.setSolde(new_compte.getSolde());

        Compte saved_compte = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved_compte);

    }

    @Override
    public void DeleteCompteById(Integer id) {
        compteRepository.deleteById(id);

    }

    @Override
    public ResponseDtoCompte Crediter(Integer id, Double e) {
        Compte compte = compteRepository.findById(id).orElseThrow();
        compte.setSolde(compte.getSolde() + e);
        Compte saved_compte = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved_compte);
    }

    @Override
    public ResponseDtoCompte Debiter(Integer id, Double e) {
        Compte compte = compteRepository.findById(id).orElseThrow();
        if(compte.getSolde() >= e) {
            compte.setSolde(compte.getSolde() - e);
        }
        Compte saved_compte = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved_compte);
    }
}
