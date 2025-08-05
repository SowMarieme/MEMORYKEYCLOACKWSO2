package com.GestionMemoire.Etudiant_Service.controller;


import com.GestionMemoire.Etudiant_Service.model.Etudiant;
import com.GestionMemoire.Etudiant_Service.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService service;

    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return service.getAll();
    }

    @PostMapping
    public Etudiant createEtudiant(@RequestBody Etudiant etudiant) {
        return service.save(etudiant);
    }
}
