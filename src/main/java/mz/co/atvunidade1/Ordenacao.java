package mz.co.atvunidade1;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Ordenacao {

    public static void bubbleSort(Estudante[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (vetor[j].compareTo(vetor[j+1]) > 0) {
                    Estudante temp = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = temp;
                }
            }
        }
    }

    public static void bubbleSortOtimizado(Estudante[] vetor) {
        int n = vetor.length;
        int count = -1;

        while (count != 0) {
            count = 0;
            for (int i = 0; i < n - 1; i++) {
                if (vetor[i].compareTo(vetor[i+1]) > 0) {
                    Estudante temp = vetor[i];
                    vetor[i] = vetor[i+1];
                    vetor[i+1] = temp;
                    count++;
                }
            }
            n--;
        }
    }

    public static void selectionSort(Estudante[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n-1; i++){
           int min = i;
           for (int j = i + 1; j < n; j++){
               if (vetor[j].compareTo(vetor[min]) < 0) {
                   min = j;
               }
           }
           Estudante temp = vetor[i];
           vetor[i] = vetor[min];
           vetor[min] = temp;
        }
    }

    public static void selectionSortEstavel(Estudante[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (vetor[j].compareTo(vetor[min]) < 0) {
                    min = j;
                }
            }
            Estudante key = vetor[min];

            while (min > i) {
                vetor[min] = vetor[min - 1];
                min--;
            }
            vetor[i] = key;
        }
    }

    public static void insertionSort(Estudante[] vetor) {
        int n = vetor.length;

        for (int i = 1; i < n; i++) {
            Estudante chave = vetor[i];
            int j = i - 1;

            while (j >= 0 && vetor[j].compareTo(chave) > 0) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = chave;
        }
    }

    public static void mergeSort(Estudante[] vetor) {
        Estudante[] auxiliar = new Estudante[vetor.length];
        mergeSort(vetor, auxiliar, 0, vetor.length - 1);
    }

    private static void mergeSort(Estudante[] vetor, Estudante[] auxiliar, int inicio, int fim) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSort(vetor, auxiliar, inicio, meio);
            mergeSort(vetor, auxiliar, meio + 1, fim);
            merge(vetor, auxiliar, inicio, meio, fim);
        }
    }

    private static void merge(Estudante[] vetor, Estudante[] auxiliar, int inicio, int meio, int fim) {
        for (int k = inicio; k <= fim; k++) {
            auxiliar[k] = vetor[k];
        }

        int i = inicio;
        int j = meio + 1;
        int k = inicio;

        while (i <= meio && j <= fim) {
            if (auxiliar[i].compareTo(auxiliar[j]) <= 0) {
                vetor[k] = auxiliar[i];
                i++;
            } else {
                vetor[k] = auxiliar[j];
                j++;
            }
            k++;
        }
        while (i <= meio) {
            vetor[k] = auxiliar[i];
            k++;
            i++;
        }
    }

    public static void quickSort(Estudante[] vetor) {
        quickSort(vetor, 0, vetor.length - 1);
    }

    private static void quickSort(Estudante[] vetor, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(vetor, left, right);
            quickSort(vetor, left, pivotIndex - 1);
            quickSort(vetor, pivotIndex + 1, right);
        }
    }
    private static int partition(Estudante[] vetor, int left, int right) {
        Estudante p = vetor[left];
        int i = left + 1;
        int j = right;

        while (i <= j) {
            if (i <= right && vetor[i].compareTo(p) <= 0) {
                i++;
            }
            else if (vetor[j].compareTo(p) > 0) {
                j--;
            }
            else {
                swap(vetor, i, j);
                i++;
                j--;
            }
        }

        swap(vetor, left, j);

        return j;
    }

    private static void swap(Estudante[] vetor, int i, int j) {
        Estudante temp = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = temp;
    }


    public static void quickSortShuffle(Estudante[] vetor) {
        List<Estudante> lista = Arrays.asList(vetor);
        Collections.shuffle(lista);
        quickSort(vetor, 0, vetor.length - 1);
    }

    public static void quickSortInt(int[] vetor) {
        quickSortInt(vetor, 0, vetor.length - 1);
    }

    private static void quickSortInt(int[] vetor, int left, int right) {
        if (left < right) {
            int pivotIndex = partitionInt(vetor, left, right);
            quickSortInt(vetor, left, pivotIndex - 1);
            quickSortInt(vetor, pivotIndex + 1, right);
        }
    }

    private static int partitionInt(int[] vetor, int left, int right) {
        int p = vetor[left];
        int i = left + 1;
        int j = right;

        while (i <= j) {
            if (i <= right && vetor[i] <= p) {
                i++;
            }
            else if (vetor[j] > p) {
                j--;
            }
            else {
                swapInt(vetor, i, j);
                i++;
                j--;
            }
        }

        swapInt(vetor, left, j);
        return j;
    }

    private static void swapInt(int[] vetor, int i, int j) {
        int temp = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = temp;
    }

    public static void javaDualPivotQuickSort(int[] vetor) {
        Arrays.sort(vetor);
    }

    public static void javaSort(Estudante[] vetor) {
        Arrays.sort(vetor);
    }

    public static void countingSort(Estudante[] vetor) {
        int n = vetor.length;
        int max = 10;
        int[] count = new int[max + 1];

        Estudante[] output = new Estudante[n];

        for (int i = 0; i < n; i++) {
            count[vetor[i].getNota()]++;
        }
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int nota = vetor[i].getNota();
            int posicao = count[nota] - 1;
            output[posicao] = vetor[i];
            count[nota]--;
        }
        System.arraycopy(output, 0, vetor, 0, n);
    }
}
