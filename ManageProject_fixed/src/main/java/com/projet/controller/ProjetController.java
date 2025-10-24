package com.projet.controller;

import com.projet.service.ProjetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProjetController {

    @Autowired
    private ProjetService projetService;

    @GetMapping("/projet/{id}")
    public String getProjetWithTaches(@PathVariable int id) {
        return projetService.afficherProjetAvecTaches(id);
    }
}
