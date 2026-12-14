
package III_Unidade_Revisao;

import java.util.ArrayList;

public class Questao3 {
    public static void main(String[] args) {
        Boletim boletim = new Boletim();
        int quantidadeNotas = lerQuantidadeNotas();

        for (int numeroNota = 1; numeroNota <= quantidadeNotas; numeroNota++) {
            lerNota(boletim, numeroNota);
        }

        apresentarResultado(boletim);
    }

    private static int lerQuantidadeNotas() {
        String texto = IO.readln("Quantidade de notas: ").trim();

        while (!Boletim.ehNumeroInteiro(texto)
                || Integer.parseInt(texto) <= 0) {
            texto = IO.readln("Quantidade invalida. Digite um numero maior que zero: ")
                    .trim();
        }

        return Integer.parseInt(texto);
    }

    private static void lerNota(Boletim boletim, int numeroNota) {
        String valor = IO.readln("Digite a nota " + numeroNota + ": ");

        while (boletim.adicionarNota(valor) == null) {
            valor = IO.readln("Digite novamente a nota " + numeroNota + ": ");
        }
    }

    private static void apresentarResultado(Boletim boletim) {
        IO.print("\nNotas: " + boletim.getNotas());
        IO.print(String.format("\nMedia: %.2f", boletim.calcularMedia()));
        IO.print("\nMaior nota: " + boletim.maiorNota());
        IO.print("\nMenor nota: " + boletim.menorNota());
        IO.print("\nSituacao: " + boletim.getSituacao());
    }
}

class Boletim {
    private static final double MENOR_NOTA = 0.0;
    private static final double MAIOR_NOTA = 10.0;
    private static final double MEDIA_MINIMA = 6.0;

    private final ArrayList<Double> notas = new ArrayList<>();

    public Double adicionarNota(String valor) {
        String texto = prepararTexto(valor);

        if (!ehNumeroDecimal(texto)) {
            IO.print("Entrada invalida. Digite um numero.");
            return null;
        }

        Double nota = Double.parseDouble(texto);
        if (nota < MENOR_NOTA || nota > MAIOR_NOTA) {
            IO.print("Nota invalida. Digite um valor entre 0 e 10.");
            return null;
        }

        notas.add(nota);
        return nota;
    }

    private String prepararTexto(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.trim().replace(',', '.');
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }

    public double maiorNota() {
        double maior = notas.get(0);
        for (double nota : notas) {
            if (nota > maior) {
                maior = nota;
            }
        }
        return maior;
    }

    public double menorNota() {
        double menor = notas.get(0);
        for (double nota : notas) {
            if (nota < menor) {
                menor = nota;
            }
        }
        return menor;
    }

    public String getSituacao() {
        return calcularMedia() >= MEDIA_MINIMA ? "aprovado" : "reprovado";
    }

    public ArrayList<Double> getNotas() {
        return new ArrayList<>(notas);
    }

    public static boolean ehNumeroInteiro(String texto) {
        if (texto == null || texto.isEmpty()) {
            return false;
        }

        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean ehNumeroDecimal(String texto) {
        if (texto == null || texto.isEmpty()) {
            return false;
        }

        int inicio = texto.charAt(0) == '-' || texto.charAt(0) == '+' ? 1 : 0;
        int quantidadePontos = 0;
        int quantidadeDigitos = 0;

        for (int i = inicio; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (Character.isDigit(caractere)) {
                quantidadeDigitos++;
            } else if (caractere == '.') {
                quantidadePontos++;
            } else {
                return false;
            }
        }

        return inicio < texto.length()
                && quantidadeDigitos > 0
                && quantidadePontos <= 1;
    }
}
