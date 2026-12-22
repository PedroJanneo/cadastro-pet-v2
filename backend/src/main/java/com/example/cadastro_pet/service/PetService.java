package com.example.cadastro_pet.service;

import com.example.cadastro_pet.model.Pet;
import com.example.cadastro_pet.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {
    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> findAll() {
        return petRepository.findAll();
    }

    public Pet findById(Long id) {
        return petRepository.findById(id)
                .orElse(null);
    }

    public Pet salvarPet(Pet pet) {
        return petRepository.save(pet);
    }

    public void excluirPet(Long id) {
        if (petRepository.existsById(id)) {
            petRepository.deleteById(id);
        }
        System.out.println("ID" + id + " não encontrado!");
    }
}
