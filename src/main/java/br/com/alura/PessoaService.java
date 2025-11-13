package br.com.alura;

import br.com.alura.refl.Transformator;

import java.lang.reflect.InvocationTargetException;

public class PessoaService {

    public PessoaDTO list() throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Pessoa pessoa = new PessoaRepository().list();

        // Forma tradicional de criar um DTO
//        PessoaDTO pessoaDTO = new PessoaDTO(pessoa.getNome(), pessoa.getCpf());

        // Criar DTO usando reflection
        PessoaDTO pessoaDTO = new Transformator().trsansformToDTO(pessoa);
        return pessoaDTO;
    }
}
