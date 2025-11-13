package br.com.alura;

import br.com.alura.refl.ObjectToJson;

import java.lang.reflect.InvocationTargetException;

public class LabMain {

    public static void main(String[] args) {
        PessoaService service = new PessoaService();
        PessoaDTO dto = null;
        try {
            dto = service.list();
        } catch (ClassNotFoundException | InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        System.out.println(">>> nome = " + dto.getNome() + " - cpf = " + dto.getCpf());

        ObjectToJson toJson = new ObjectToJson();
        System.out.println(">>> JSON: " + toJson.transform(new Pessoa(1L, "João", "123456")));
    }
}
