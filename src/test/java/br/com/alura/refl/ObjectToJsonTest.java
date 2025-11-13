package br.com.alura.refl;

import br.com.alura.Pessoa;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObjectToJsonTest {

    Pessoa pessoa = PessoaFixture.buildPessoa();

    @Test
    public void shouldTransform() {
        ObjectToJson objectToJson = new ObjectToJson();
        String actual = objectToJson.transform(pessoa);

        System.out.println(actual);

        Assertions.assertInstanceOf(String.class, actual);
    }
}