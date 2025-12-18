package mz.co.atvunidade1;

import java.util.Arrays;
import java.util.Comparator;

public class AnaliseBusca {

    interface AlgoritmoBusca {
        int executar();
    }

    private static final int NUM_EXECUCOES = 20;
    private static final int WARMUP = 5;

    public static void main(String[] args) {
        int tamanho = 20000;          // Opções: 20000, 100000, 500000
        String cenario = "Ordenado";  // Opções: "Desordenado", "Ordenado"

        Estudante[] vetor = prepararVetor(tamanho, cenario);
        int notaAlvo = -1;

        System.out.println("Algoritmo;Tamanho;Cenario;Tempo_Medio_ns");

        executarTeste(() -> Busca.binariaRecursiva(vetor, notaAlvo), "linearinterativa", tamanho, cenario);
    }

    private static void executarTeste(AlgoritmoBusca algoritmo, String nomeAlgoritmo, int tamanho, String nomeCenario) {
        long tempoTotal = 0;

        for (int i = 0; i < NUM_EXECUCOES + WARMUP; i++) {
            long inicio = System.nanoTime();
            algoritmo.executar();
            long fim = System.nanoTime();

            if (i >= WARMUP) tempoTotal += (fim - inicio);
        }

        double media = (double) tempoTotal / NUM_EXECUCOES;
        System.out.printf("%s;%d;%s;%.2f%n", nomeAlgoritmo, tamanho, nomeCenario, media);
    }

    private static Estudante[] prepararVetor(int tamanho, String cenario) {
        Estudante[] vetor = Gerador.gerarEstudantes(tamanho);

        if (cenario.equals("Ordenado")) {
            Arrays.sort(vetor, Comparator.comparingInt(Estudante::getNota));
        } else if (!cenario.equals("Desordenado")) {
            throw new IllegalArgumentException("Cenario invalido: " + cenario);
        }

        return vetor;
    }
}