package com.example.cadastro_pet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


@Entity
@Table(name = "pet")
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column
    private String nome;
    @Column
    private String sobrenome;

    @Column(nullable = false)
    @NotNull(message = "O genero do animal não pode ser nulo")
    private Genero genero;

    @Column(name = "especie",nullable = false)
    @NotNull(message = "Tipo (especie) do animal não pode ser nulo")
    private TipoPet tipoPet;
    private int numeroCasa;
    private String cidade;
    private String rua;
    private double idade;
    private double peso;
    private String raca;
    private Date dataCadastro;


}
