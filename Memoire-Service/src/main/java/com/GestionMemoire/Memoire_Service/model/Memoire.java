package com.GestionMemoire.Memoire_Service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Entity
public class Memoire {

    // Getters & setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String titre;
    @Setter
    private String description;
    @Setter
    private LocalDate dateDepot;
    @Setter
    private Long etudiantId; // Lien vers l'étudiant

    public Memoire() {}

    public Memoire(String titre, String description, LocalDate dateDepot, Long etudiantId) {
        this.titre = titre;
        this.description = description;
        this.dateDepot = dateDepot;
        this.etudiantId = etudiantId;
    }

}
