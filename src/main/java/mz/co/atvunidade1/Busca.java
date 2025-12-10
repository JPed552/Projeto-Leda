package mz.co.atvunidade1;

public class Busca {

    public static int linearIterativa(Estudante[] vetor, int notaAlvo) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i].getNota() == notaAlvo) {
                return i;
            }
        }
        return -1;
    }

    public static int linearRecursiva(Estudante[] vetor, int notaAlvo) {
        return linearRecursiva(vetor, notaAlvo, 0);
    }

        private static int linearRecursiva(Estudante[] vetor, int notaAlvo, int indice) {
            if (indice >= vetor.length) {
                return -1;
            }

            if (vetor[indice].getNota() == notaAlvo) {
                return indice;
            }

            return linearRecursiva(vetor, notaAlvo, indice + 1);
        }

    public static int linearDuasPontas(Estudante[] vetor, int notaAlvo) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio <= fim) {
            if (vetor[inicio].getNota() == notaAlvo) {
                return inicio;
            }
            if (vetor[fim].getNota() == notaAlvo) {
                return fim;
            }
            inicio++;
            fim--;
        }
        return -1;
    }

    public static int binariaIterativa(Estudante[] vetor, int notaAlvo) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            int notaMeio = vetor[meio].getNota();

            if (notaMeio == notaAlvo) {
                return meio;
            }
            if (notaMeio < notaAlvo) {
                inicio = meio + 1;
            }
            else {
                fim = meio - 1;
            }
        }
        return -1;
    }

    public static int binariaRecursiva(Estudante[] vetor, int notaAlvo) {
        return binariaRecursiva(vetor, notaAlvo, 0, vetor.length - 1);
    }

        private static int binariaRecursiva(Estudante[] vetor, int notaAlvo, int inicio, int fim) {
            if (inicio > fim) {
                return -1;
            }

            int meio = (inicio + fim) / 2;
            int notaMeio = vetor[meio].getNota();

            if (notaMeio == notaAlvo) {
                return meio; // Achou
            }
            if (notaMeio < notaAlvo) {
                // Busca na metade direita
                return binariaRecursiva(vetor, notaAlvo, meio + 1, fim);

            } else {
                // Busca na metade esquerda
                return binariaRecursiva(vetor, notaAlvo, inicio, meio - 1);
            }

        }
}
