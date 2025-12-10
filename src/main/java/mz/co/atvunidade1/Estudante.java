package mz.co.atvunidade1;

public class Estudante implements Comparable<Estudante> {
    private int matricula;
    private String nome;
    private int nota;

    public Estudante(int matricula, String nome, int nota) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota = nota;
    }

    public int getNota() {
        return nota;
    }

    @Override
    public int compareTo(Estudante outro) {
        // Nota Decrescente
        if (this.nota != outro.nota) {
            return outro.nota - this.nota;
        }
        // Nome Crescente se a nota for igual
        int nomeCompare = this.nome.compareTo(outro.nome);
        if (nomeCompare != 0) {
            return nomeCompare;
        }
        // Matrícula (criterio de desempate
        return Integer.compare(this.matricula, outro.matricula);
    }

    @Override
    public String toString() {
        return String.format("Nota: %d | Nome: %s | Matrícula: %d", nota, nome, matricula);
    }
}