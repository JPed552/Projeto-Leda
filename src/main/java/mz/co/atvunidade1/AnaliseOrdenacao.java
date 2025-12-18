package mz.co.atvunidade1;

import java.util.Arrays;

public class AnaliseOrdenacao {

    interface AlgoritmoOrdenacao {
        void ordenar(Estudante[] vetor);
    }

    private static final int NUM_EXECUCOES = 20;
    private static final int WARMUP = 5;

    public static void main(String[] args) {
        int tamanho = 80000;

        //troca de gerador de vetor aqui:
        Estudante[] vetor = gerarVetorInvertido(tamanho);
        String nomeCenario = "Invertido";


        //Troca de algoritmo aqui:
        executarTeste(Ordenacao::mergeSort, "MergeSort", tamanho, nomeCenario, vetor);
    }

    private static void executarTeste(AlgoritmoOrdenacao algoritmo, String nomeAlgoritmo, int tamanho, String nomeCenario, Estudante[] vetorOriginal) {
        long tempoTotal = 0;

        for (int i = 0; i < NUM_EXECUCOES + WARMUP; i++) {
            Estudante[] vetorTeste = vetorOriginal.clone();

            long inicio = System.nanoTime();

            algoritmo.ordenar(vetorTeste);

            long fim = System.nanoTime();

            if (i >= WARMUP) {
                tempoTotal += (fim - inicio);
            }
        }

        double media = (tempoTotal / (double) NUM_EXECUCOES) / 1_000_000.0;
        System.out.printf("%s;%d;%s;%.4f%n", nomeAlgoritmo, tamanho, nomeCenario, media);
    }

    private static Estudante[] gerarVetorAleatorio(int tamanho) {
        return Gerador.gerarEstudantes(tamanho);
    }

    private static Estudante[] gerarVetorOrdenado(int tamanho) {
        Estudante[] vetor = Gerador.gerarEstudantes(tamanho);
        Arrays.sort(vetor);
        return vetor;
    }

    private static Estudante[] gerarVetorInvertido(int tamanho) {
        Estudante[] vetor = gerarVetorOrdenado(tamanho);
        int n = vetor.length;
        for (int i = 0; i < n / 2; i++) {
            Estudante temp = vetor[i];
            vetor[i] = vetor[n - 1 - i];
            vetor[n - 1 - i] = temp;
        }
        return vetor;
    }
}