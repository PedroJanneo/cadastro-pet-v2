package com.example.cadastro_pet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(
            regexp = "^[\\p{L}]+(?:\\s+[\\p{L}]+)+$",
            message = "Informe nome e sobrenome do pet."
    )
    @Column(name = "nome_completo")
    private String nomeCompleto;

    @Enumerated(EnumType.STRING)
    @Column(name = "genero", nullable = false)
    @NotNull(message = "Sexo inválido. Use Macho ou Femea.")
    private Genero genero;

    @Enumerated(EnumType.STRING)
    @Column(name = "especie", nullable = false)
    @NotNull(message = "Tipo inválido. Use Cachorro ou Gato.")
    private TipoPet tipoPet;

    @Column(name = "numero")
    private Integer numeroCasa;

    @Column(name = "cidade", nullable = false)
    @NotBlank(message = "Informe a cidade.")
    private String cidade;

    @Column(name = "rua", nullable = false)
    @NotBlank(message = "Informe a rua.")
    private String rua;

    @DecimalMin(
            value = "0.0",
            inclusive = false,
            message = "A idade deve ser um número maior que 0 e no máximo 20 anos."
    )
    @DecimalMax(
            value = "20.0",
            inclusive = true,
            message = "A idade deve ser um número maior que 0 e no máximo 20 anos."
    )
    @Column(name = "idade")
    private Double idade;

    @DecimalMin(
            value = "0.5",
            inclusive = true,
            message = "O peso deve ser um número entre 0,5kg e 60kg."
    )
    @DecimalMax(
            value = "60.0",
            inclusive = true,
            message = "O peso deve ser um número entre 0,5kg e 60kg."
    )
    @Column(name = "peso")
    private Double peso;

    @Pattern(
            regexp = "^(?=[\\p{L} -]*[\\p{L}])[\\p{L} -]+$",
            message = "A raça deve conter apenas letras, espaços e hífen."
    )
    @Column(name = "raca", length = 50)
    private String raca;

    @CreationTimestamp
    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private Instant dataCadastro;

    @PrePersist
    @PreUpdate
    private void normalizarCamposOpcionais() {
        if (nomeCompleto != null) {
            String trimmed = nomeCompleto.trim();
            nomeCompleto = trimmed.isEmpty() ? null : trimmed;
        }
        if (raca != null) {
            String trimmed = raca.trim();
            raca = trimmed.isEmpty() ? null : trimmed;
        }
        if (cidade != null) {
            cidade = cidade.trim();
        }
        if (rua != null) {
            rua = rua.trim();
        }
    }

    public Long getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public TipoPet getTipoPet() {
        return tipoPet;
    }

    public void setTipoPet(TipoPet tipoPet) {
        this.tipoPet = tipoPet;
    }

    public Integer getNumeroCasa() {
        return numeroCasa;
    }

    public void setNumeroCasa(Integer numeroCasa) {
        this.numeroCasa = numeroCasa;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public Double getIdade() {
        return idade;
    }

    public void setIdade(Double idade) {
        this.idade = idade;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Instant getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Instant dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
