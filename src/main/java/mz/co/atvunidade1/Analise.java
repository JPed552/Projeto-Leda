package mz.co.atvunidade1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Analise {

    private static final int NUM_EXECUCOES = 20;
    private static final int WARMUP = 5;

    public static void main(String[] args) {
        int[] tamanhos = {2000, 5000, 10000};

        for (int tamanho : tamanhos) {
            Estudante[] vetor = gerarVetorAleatorio(tamanho);

            executarTeste("BubbleSort", tamanho, "Aleatorio", vetor);
        }

    }

    private static void executarTeste(String nomeAlgoritmo, int tamanho, String nomeCenario, Estudante[] vetorOriginal) {
        long tempoTotal = 0;

        for (int i = 0; i < NUM_EXECUCOES + WARMUP; i++) {
            Estudante[] vetorTeste = vetorOriginal.clone();

            long inicio = System.nanoTime();

            switch(nomeAlgoritmo) {
                case "BubbleSort": Ordenacao.bubbleSort(vetorTeste); break;
                case "BubbleSortOtimizado": Ordenacao.bubbleSortOtimizado(vetorTeste); break;
                case "SelectionSort": Ordenacao.selectionSort(vetorTeste); break;
                case "InsertionSort": Ordenacao.insertionSort(vetorTeste); break;
                case "MergeSort": Ordenacao.mergeSort(vetorTeste); break;
                case "QuickSort": Ordenacao.quickSort(vetorTeste); break;
                case "QuickSortShuffle": Ordenacao.quickSortShuffle(vetorTeste); break;
                case "JavaSort": Ordenacao.javaSort(vetorTeste); break;
                case "CountingSort": Ordenacao.countingSort(vetorTeste); break;
                default: System.out.println("Algoritmo não encontrado!"); return;
            }
            // --------------------------------------

            long fim = System.nanoTime();

            if (i >= WARMUP) {
                tempoTotal += (fim - inicio);
            }
        }

        double media = (tempoTotal / (double) NUM_EXECUCOES) / 1_000_000.0;
        System.out.printf("%s;%d;%s;%.4f%n", nomeAlgoritmo, tamanho, nomeCenario, media);
    }

    private static Estudante[] gerarVetorAleatorio(int tamanho) {
        Estudante[] vetor = new Estudante[tamanho];
        Random rand = new Random();

        for (int i = 0; i < tamanho; i++) {

            vetor[i] = new Estudante(i, "Aluno " + i, rand.nextInt(11));
        }
        return vetor;
    }

    private static Estudante[] gerarVetorOrdenado(int tamanho) {
        Estudante[] vetor = gerarVetorAleatorio(tamanho);
        Ordenacao.javaSort(vetor); // Deixa pratinho pronto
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

