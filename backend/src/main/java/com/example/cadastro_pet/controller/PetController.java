package com.example.cadastro_pet.controller;

import com.example.cadastro_pet.model.Pet;
import com.example.cadastro_pet.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping()
    public List<Pet> findAll() {
        return petService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Pet pet = petService.findById(id);
        return ResponseEntity.ok().body(pet);
    }

    @PostMapping
    public Pet save(@RequestBody Pet pet) {
        return petService.salvarPet(pet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPet(@PathVariable Long id) {
        petService.excluirPet(id);
        return ResponseEntity.noContent().build();
    }
}
