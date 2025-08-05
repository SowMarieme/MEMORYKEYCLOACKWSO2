package com.GestionMemoire.Etudiant_Service.repository;


import com.GestionMemoire.Etudiant_Service.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
