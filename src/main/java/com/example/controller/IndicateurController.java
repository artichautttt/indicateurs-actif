package com.example.controller;

import com.example.model.Indicateur;
import com.example.service.IndicateurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/indicateurs")
public class IndicateurController{
    private IndicateurService indicateurService;
    public IndicateurController( IndicateurService indicateurService){
        this.indicateurService=indicateurService;
    }

    @GetMapping
    public List< Indicateur> getAllIndicateurs(){
        return indicateurService.getAllIndicateurs();
    }

    @PostMapping
    public Indicateur createIndicateur(@RequestBody Indicateur indicateur){
        return indicateurService.saveIndicateur(indicateur);
    }

    @PutMapping("/{id}")
    public Indicateur updateIndicateur(@PathVariable Long id, @RequestBody Indicateur indicateur) {
        return indicateurService.updateIndicateur(id, indicateur);
    }
    @DeleteMapping("/{id}")
    public void deleteIndicateur(@PathVariable Long id){
        indicateurService.deleteIndicateur(id);
    }
}