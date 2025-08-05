package com.GestionMemoire.Etudiant_Service.service;


import com.GestionMemoire.Etudiant_Service.model.Etudiant;
import com.GestionMemoire.Etudiant_Service.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    @Autowired
    private EtudiantRepository repository;

    public List<Etudiant> getAll() {
        return repository.findAll();
    }

    public Etudiant save(Etudiant e) {
        return repository.save(e);
    }
}
