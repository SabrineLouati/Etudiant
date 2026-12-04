package com.sesame.etudiants.controller;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.service.EtudiantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    // Injection de dépendance par le constructeur
    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    // Lister tous les étudiants
    @GetMapping
    public List<Etudiant> lister() {
        return service.lister();
    }

    // Rechercher par filière : GET /api/etudiants?filiere=Informatique
    @GetMapping(params = "filiere")
    public List<Etudiant> rechercher(@RequestParam String filiere) {
        return service.rechercherParFiliere(filiere);
    }

    // Lire un étudiant
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> lire(@PathVariable Long id) {
        Etudiant e = service.trouver(id);
        if (e == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(e);
    }

    // Créer
    @PostMapping
    public ResponseEntity<Etudiant> creer(@RequestBody Etudiant etudiant) {
        Etudiant cree = service.creer(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (!service.supprimer(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // IllegalArgumentException lancée par le service -> 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> mauvaiseRequete(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("erreur", ex.getMessage()));
    }
}
