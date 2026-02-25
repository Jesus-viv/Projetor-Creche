package br.com.creche.model;

import java.time.LocalDate;

public class Professor {

    private int idProfessor;
    private String nome;
    private String cargo; // Professor / Coordenador / Auxiliar
    private LocalDate dataContratacao;
    private boolean ativo;

    public Professor() {}

    public Professor(int idProfessor, String nome, String cargo,
                     LocalDate dataContratacao, boolean ativo) {
        this.idProfessor = idProfessor;
        this.nome = nome;
        this.cargo = cargo;
        this.dataContratacao = dataContratacao;
        this.ativo = ativo;
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public LocalDate getDataContratacao() {
        return dataContratacao;
    }

    public void setDataContratacao(LocalDate dataContratacao) {
        this.dataContratacao = dataContratacao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return nome + " - " + cargo;
    }
}