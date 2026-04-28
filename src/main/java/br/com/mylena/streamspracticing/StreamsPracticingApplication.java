package br.com.mylena.streamspracticing;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

import static br.com.mylena.streamspracticing.Pessoa.cadastro;

@SpringBootApplication
public class StreamsPracticingApplication {

    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        System.out.println("Quantas pessoas deseja cadastrar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < quantidade; i++) {
            cadastro();
        }

        System.out.println();
        System.out.println("**Lista de mulheres cadastradas**");
        listarMulheres();

    }

    static List<String> listarMulheres() {
        return Pessoa.listar().stream()
                .filter(pessoa -> pessoa.getSexo().equals("F"))
                .map(Pessoa::getNome)
                .toList();
    }

}
