package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_aluno")
public class EstudanteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "nome")
    private String nomeAluno;
    private String email;
    @Column(name = "idade")
    private Integer idadeAluno;

    public EstudanteModel(Long id, String nome, String email, Integer idade) {
        this.id = id;
        this.nomeAluno = nome;
        this.email = email;
        this.idadeAluno = idade;
    }

    public EstudanteModel(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdadeAluno() {
        return idadeAluno;
    }

    public void setIdadeAluno(Integer idadeAluno) {
        this.idadeAluno = idadeAluno;
    }
}
