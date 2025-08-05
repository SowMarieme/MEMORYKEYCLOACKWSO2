package com.GestionMemoire.Memoire_Service.service;

import com.GestionMemoire.Memoire_Service.model.Memoire;
import com.GestionMemoire.Memoire_Service.repository.MemoireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemoireService {

    @Autowired
    private MemoireRepository repository;

    // 🔍 Lire tous les mémoires
    public List<Memoire> getAll() {
        return repository.findAll();
    }

    // 📄 Lire un mémoire par son ID
    public Optional<Memoire> getById(Long id) {
        return repository.findById(id);
    }

    // ➕ Créer un nouveau mémoire
    public Memoire save(Memoire memoire) {
        return repository.save(memoire);
    }

    // ♻️ Mettre à jour un mémoire existant
    public Optional<Memoire> update(Long id, Memoire memoireDetails) {
        return repository.findById(id).map(memoire -> {
            memoire.setTitre(memoireDetails.getTitre());
            memoire.setDescription(memoireDetails.getDescription());
            memoire.setDateDepot(memoireDetails.getDateDepot());
            memoire.setEtudiantId(memoireDetails.getEtudiantId());
            return repository.save(memoire);
        });
    }

    // ❌ Supprimer un mémoire
    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // 🎓 Récupérer les mémoires par ID d'étudiant
    public List<Memoire> findByEtudiant(Long etudiantId) {
        return repository.findByEtudiantId(etudiantId);
    }
}
