package com.GestionMemoire.Memoire_Service.repository;


import com.GestionMemoire.Memoire_Service.model.Memoire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemoireRepository extends JpaRepository<Memoire, Long> {
    List<Memoire> findByEtudiantId(Long etudiantId);
}
