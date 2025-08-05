package com.GestionMemoire.Memoire_Service.controller;

import com.GestionMemoire.Memoire_Service.model.Memoire;
import com.GestionMemoire.Memoire_Service.service.MemoireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/memoires")
public class MemoireController {

    @Autowired
    private MemoireService service;

    // 🔍 Lire tous les mémoires
    @GetMapping
    public List<Memoire> getAll() {
        return service.getAll();
    }

    // 📄 Lire un mémoire par ID
    @GetMapping("/{id}")
    public ResponseEntity<Memoire> getById(@PathVariable Long id) {
        Optional<Memoire> memoire = service.getById(id);
        return memoire.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ➕ Créer un nouveau mémoire
    @PostMapping
    public Memoire save(@RequestBody Memoire memoire) {
        return service.save(memoire);
    }

    // ♻️ Mettre à jour un mémoire existant
    @PutMapping("/{id}")
    public ResponseEntity<Memoire> update(@PathVariable Long id, @RequestBody Memoire memoireDetails) {
        Optional<Memoire> updated = service.update(id, memoireDetails);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ❌ Supprimer un mémoire
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        return deleted ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // 🎓 Récupérer les mémoires par ID étudiant
    @GetMapping("/etudiant/{id}")
    public List<Memoire> getByEtudiant(@PathVariable Long id) {
        return service.findByEtudiant(id);
    }
}
