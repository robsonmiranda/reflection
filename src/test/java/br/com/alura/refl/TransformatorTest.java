package br.com.alura.refl;

import br.com.alura.Endereco;
import br.com.alura.Pessoa;
import br.com.alura.PessoaDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;

class TransformatorTest {

    @Test
    public void shouldTransform() throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Pessoa pessoa = PessoaFixture.buildPessoa();
        Transformator transformator = new Transformator();
        PessoaDTO pessoaDTO = transformator.trsansformToDTO(pessoa);
        assertInstanceOf(PessoaDTO.class, pessoaDTO);
        assertEquals(pessoa.getNome(), pessoaDTO.getNome());
        assertEquals(pessoa.getCpf(), pessoaDTO.getCpf());
    }

    @Test
    public void shouldTransform2() throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Pessoa pessoa = new Pessoa(1L, "João", "1234");
        Transformator transformator = new Transformator();
        PessoaDTO pessoaDTO = transformator.trsansformToDTO(pessoa);
        assertAll("Deve validar todos os atributos",
                () -> assertInstanceOf(PessoaDTO.class, pessoaDTO),
                () -> assertEquals(pessoa.getNome(), pessoaDTO.getNome()),
                () -> assertEquals(pessoa.getCpf(), pessoaDTO.getCpf())
        );
    }

    @Test
    public void shouldNotTransform() {
        Assertions.assertThrows(ClassNotFoundException.class, () -> {
            Transformator transformator = new Transformator();
            Endereco endereco = new Endereco("Teste", 10);
            PessoaDTO pessoaDTO = transformator.trsansformToDTO(endereco);
        });
    }

    @Test
    public void shouldNotTransformSemLambda() {
        try {
            Transformator transformator = new Transformator();
            Endereco endereco = new Endereco("Teste", 10);

            // Deve lançar a exceção aqui
            transformator.trsansformToDTO(endereco);

            // Se não lançar, o teste deve falhar
            Assertions.fail("Era esperado ClassNotFoundException, mas nenhuma exceção foi lançada.");

        } catch (ClassNotFoundException e) {
            System.out.println(">>> Lançou ClassNotFoundException");
        } catch (InvocationTargetException e) {
            System.out.println(">>> Lançou InvocationTargetException");
        } catch (NoSuchMethodException e) {
            System.out.println(">>> Lançou NoSuchMethodException");
        } catch (InstantiationException e) {
            System.out.println(">>> Lançou InstantiationException");
        } catch (IllegalAccessException e) {
            System.out.println(">>> Lançou IllegalAccessException");
        }
    }

    @Test
    public void shouldTransformWhenSomeFieldIsNull() throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Pessoa pessoa = new Pessoa(1L, "João", null);
        Transformator transformator = new Transformator();
        PessoaDTO pessoaDTO = transformator.trsansformToDTO(pessoa);
        assertInstanceOf(PessoaDTO.class, pessoaDTO);
        assertEquals(pessoa.getNome(), pessoaDTO.getNome());
        assertEquals(pessoa.getCpf(), pessoaDTO.getCpf());
        assertNull(pessoaDTO.getCpf());
    }
}