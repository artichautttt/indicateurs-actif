package com.example.service;

import com.example.model.Indicateur;
import com.example.repository.IndicateurRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IndicateurService {
    private IndicateurRepo indicateurRepo;
    public IndicateurService(IndicateurRepo indicateurRepo){
       this.indicateurRepo=indicateurRepo;
    }

    public List<Indicateur> getAllIndicateurs(){
        return indicateurRepo.findAll();
    }
    public Indicateur saveIndicateur(Indicateur indicateur ){
        return indicateurRepo.save(indicateur);
    }
    public void deleteIndicateur(Long id){
        indicateurRepo.deleteById(id);
    }
    public Indicateur updateIndicateur(Long id, Indicateur indicateur) {
        Indicateur indicateur1 = indicateurRepo.findById(id).orElseThrow();
        indicateur1.setNom(indicateur.getNom());
        indicateur1.setValeur(indicateur.getValeur());
        indicateur1.setUnite(indicateur.getUnite());
        indicateur1.setDateMesure(indicateur.getDateMesure());
        indicateur1.setActif(indicateur.getActif());
        return indicateurRepo.save(indicateur1);
    }

}