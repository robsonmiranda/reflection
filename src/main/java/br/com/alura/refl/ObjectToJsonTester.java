package br.com.alura.refl;

import br.com.alura.Pessoa;

public class ObjectToJsonTester {

    public static void main(String... args) {
        Pessoa pessoa = new Pessoa(1L, "João", "12345");
        ObjectToJson objectToJson = new ObjectToJson();
        String json = objectToJson.transform(pessoa);
        System.out.println(json);
    }
}
