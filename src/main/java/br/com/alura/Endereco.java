package br.com.alura;

public class Endereco {

    private String rua;
    private Integer numero;

    public Endereco() {
    }

    public Endereco(String rua, Integer numero) {
        this.rua = rua;
        this.numero = numero;
    }

    public String getRua() {
        return rua;
    }

    public Integer getNumero() {
        return numero;
    }
}
