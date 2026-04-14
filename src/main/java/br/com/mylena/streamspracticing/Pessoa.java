package br.com.mylena.streamspracticing;

import java.util.ArrayList;
import java.util.List;

import static br.com.mylena.streamspracticing.StreamsPracticingApplication.scanner;

public class Pessoa {
    private String nome;
    private String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome;
        this.sexo = sexo;
    }

    public Pessoa() {}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    static List<Pessoa> listaCadastrada = new ArrayList<>();

    static void cadastro() {
        System.out.println("Digite o nome e o sexo: (Juliana-F)");
        String novaPessoa = scanner.nextLine();

        String[] infos = novaPessoa.split("-");
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(infos[0]);
        pessoa.setSexo(infos[1]);

        listaCadastrada.add(pessoa);
    }

    static List<Pessoa> listar() {
        return listaCadastrada;
    }
}
