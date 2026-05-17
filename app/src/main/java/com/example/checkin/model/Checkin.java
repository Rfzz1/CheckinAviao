package com.example.checkin.model;

public class Checkin {

    private String nome;
    private String cpf;
    private String origem;
    private String destino;
    private String data;

    // CONSTRUTOR VAZIO
    public Checkin() {

    }

    // CONSTRUTOR NORMAL
    public Checkin(
            String nome,
            String cpf,
            String origem,
            String destino,
            String data
    ){

        this.nome = nome;
        this.cpf = cpf;
        this.origem = origem;
        this.destino = destino;
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
