package mz.co.atvunidade1;

import java.util.Random;

public class Gerador {

    public static Estudante[] gerarEstudantes(int quantidade) {
        Estudante[] estudantes = new Estudante[quantidade];
        Random random = new Random();

        // Arrays auxiliares apenas para gerar nomes variados
        String[] nomes = {"Ana", "Bruno", "Carlos", "Daniela", "Eduardo", "Fernanda"};
        String[] sobrenomes = {"Silva", "Santos", "Oliveira", "Souza", "Pereira"};

        for (int i = 0; i < quantidade; i++) {
            int matricula = 20240000 + i;
            // Gera nota de 0 a 100
            int nota = random.nextInt(11);
            // Gera um nome aleatório visualmente agradável
            String nome = nomes[random.nextInt(nomes.length)] + " " +
                    sobrenomes[random.nextInt(sobrenomes.length)];

            estudantes[i] = new Estudante(matricula, nome, nota);
        }

        return estudantes;
    }
}