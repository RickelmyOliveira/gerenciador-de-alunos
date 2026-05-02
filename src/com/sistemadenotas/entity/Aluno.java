package com.sistemadenotas.entity;

public class Aluno {
    private String nome;
    private double[] notas;

    public Aluno(String nome, int quantidadeProvas) {
        this.nome = nome;
        this.notas = new double[quantidadeProvas];
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return notas.length > 0 ? soma / notas.length : 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotaIndividual(int indice, double valor) {
        if (indice >= 0 && indice < notas.length) {
            this.notas[indice] = valor;
        }
    }
}