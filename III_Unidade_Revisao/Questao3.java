/*O que desenvolver:
12. Crie uma classe Boletim que armazene as notas de um estudante em uma coleção
ArrayList<Double>.
13. Implemente um método adicionarNota(String valor), que converta o texto recebido para Double e
armazene a nota.
14. Implemente métodos para calcular a média, identificar a maior nota e identificar a menor nota.
15. Valide as notas para aceitar somente valores entre 0 e 10. Trate entradas que não representem
números.
16. Exiba as notas, a média, a maior nota e a menor nota.
Desafio adicional:
Permita que o usuário informe quantas notas deseja cadastrar e apresente uma mensagem indicando
se a média é suficiente para aprovação. */

package III_Unidade_Revisao;

import java.util.ArrayList;

public class Questao3 {
    public static void main(String[] args) {
        Boletim boletim = new Boletim();
        String quantidadeTexto = IO.readln("Quantas notas deseja cadastrar? ").trim();

        while (!Boletim.ehNumeroInteiro(quantidadeTexto)
                || Integer.parseInt(quantidadeTexto) <= 0) {
            quantidadeTexto = IO.readln(
                    "Quantidade invalida. Digite um numero maior que zero: ").trim();
        }

        int quantidade = Integer.parseInt(quantidadeTexto);
        for (int i = 0; i < quantidade; i++) {
            String valor = IO.readln("Digite a nota " + (i + 1) + ": ");

            while (boletim.adicionarNota(valor) == null) {
                valor = IO.readln("Digite novamente a nota " + (i + 1) + ": ");
            }
        }

        IO.print("\nNotas cadastradas: " + boletim.getNotas());
        IO.print(String.format("\nMedia: %.2f", boletim.calcularMedia()));
        IO.print("\nMaior nota: " + boletim.maiorNota());
        IO.print("\nMenor nota: " + boletim.menorNota());
        IO.print("\n" + (boletim.calcularMedia() >= 6.0
                ? "Situacao: aprovado."
                : "Situacao: reprovado."));
    }
}

class Boletim {
    private final ArrayList<Double> notas = new ArrayList<>();

    public Double adicionarNota(String valor) {
        if (valor == null) {
            IO.print("Entrada invalida. Digite um numero.");
            return null;
        }

        String texto = valor.trim().replace(',', '.');
        if (!ehNumeroDecimal(texto)) {
            IO.print("Entrada invalida. Por favor, insira um numero.");
            return null;
        }

        // A conversao ocorre somente depois da validacao caractere por caractere.
        Double nota = Double.parseDouble(texto);
        if (nota < 0 || nota > 10) {
            IO.print("Nota invalida. Deve estar entre 0 e 10.");
            return null;
        }

        notas.add(nota);
        return nota;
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

        int inicio = (texto.charAt(0) == '+' || texto.charAt(0) == '-') ? 1 : 0;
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

    public ArrayList<Double> getNotas() {
        return new ArrayList<>(notas);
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
}
