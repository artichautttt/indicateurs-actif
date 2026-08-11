package com.example.service;

import com.example.model.Actif;
import com.example.repository.ActifRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActifService {
    private ActifRepo actifRepo;
    public ActifService( ActifRepo actifRepo){
        this.actifRepo=actifRepo;
    }

    public List<Actif> getAllActifs(){
        return actifRepo.findAll();
    }
    public Actif saveActif(Actif actif ){
        return actifRepo.save(actif);
    }
    public void deleteActif(Long id){
        actifRepo.deleteById(id);
    }
    public Actif updateActif( Long id, Actif actif){
        Optional<Actif> actifOptional = actifRepo.findById(id);
        Actif actif1 = actifOptional.orElseThrow();
        actif1.setNom(actif.getNom());
        actif1.setStatut(actif.getStatut());
        actif1.setType(actif.getType());
        return actifRepo.save(actif1);
    }

}