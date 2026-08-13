package com.example.controller;

import com.example.model.Actif;
import com.example.service.ActifService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actifs")
public class ActifController {
    private ActifService actifService;

    public ActifController(ActifService actifService) {
        this.actifService = actifService;
    }

    @GetMapping
    public List<Actif> getAllActifs() {
        return actifService.getAllActifs();
    }

    @PostMapping
    public Actif createActif(@RequestBody Actif actif) {
        return actifService.saveActif(actif);
    }

    @PutMapping("/{id}")
    public Actif updateActif(@PathVariable Long id, @RequestBody Actif actif){
        return actifService.updateActif(id,actif);
    }

    @DeleteMapping("/{id}")
    public void deleteActif(@PathVariable Long id) {
        actifService.deleteActif(id);
    }
}