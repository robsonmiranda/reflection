package br.com.alura.refl;

import br.com.alura.Pessoa;

public class PessoaFixture {

    public static Pessoa buildPessoa() {
        return new Pessoa(1L, "João", "123");
    }
}
