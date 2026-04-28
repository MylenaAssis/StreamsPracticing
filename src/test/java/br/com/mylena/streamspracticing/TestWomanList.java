package br.com.mylena.streamspracticing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static br.com.mylena.streamspracticing.Pessoa.listaCadastrada;
import static br.com.mylena.streamspracticing.StreamsPracticingApplication.listarMulheres;

public class TestWomanList {

    @Test
    public void test() {

        Pessoa pessoa1 = new Pessoa("Ana", "F");
        Pessoa pessoa2 = new Pessoa("Bia", "F");
        Pessoa pessoa3 = new Pessoa("Luciano", "M");
        Pessoa pessoa4 = new Pessoa("Mário", "M");

        listaCadastrada.add(pessoa1);
        listaCadastrada.add(pessoa2);
        listaCadastrada.add(pessoa3);
        listaCadastrada.add(pessoa4);

        List<String> mulheres = listarMulheres();

        Assertions.assertFalse(mulheres.contains("Mario"));
        Assertions.assertFalse(mulheres.contains("Luciano"));
        Assertions.assertTrue(mulheres.contains("Bia"));
    }
}
