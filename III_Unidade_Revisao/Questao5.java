/* O que desenvolver:
23. Crie um programa que receba nome de cliente, valor de compra e tipo de cliente.
24. A versão inicial deve conter, intencionalmente, nomes pouco claros, números mágicos, métodos
extensos e repetição de código.
25. Depois, refatore o programa: substitua nomes genéricos por nomes significativos; extraia
constantes; divida métodos extensos; elimine duplicações; e mantenha cada método com uma
responsabilidade clara.
26. Mantenha o comportamento do programa após a refatoração.
27. Entregue as duas versões ou apresente um registro claro das principais mudanças realizadas.
Desafio adicional:
Inclua validação para impedir valores de compra negativos e explique como a refatoração melhorou a
manutenção do programa. */

package III_Unidade_Revisao;

public class Questao5 {
    private static final double DESCONTO_VIP = 0.10;
    private static final double DESCONTO_ESTUDANTE = 0.05;

    public static void main(String[] args) {
        String nomeCliente = IO.readln("Nome do cliente: ");
        double valorCompra = Double.parseDouble(IO.readln("Valor da compra: "));
        String tipoCliente = IO.readln("Tipo de cliente (VIP, estudante ou comum): ");

        if (!validarValorCompra(valorCompra)) {
            IO.print("Valor da compra invalido. O valor nao pode ser negativo.");
            return;
        }

        double valorFinal = calcularValorFinal(valorCompra, tipoCliente);
        apresentarResumo(nomeCliente, valorCompra, valorFinal);
    }

    private static boolean validarValorCompra(double valorCompra) {
        return valorCompra >= 0;
    }

    private static double calcularValorFinal(double valorCompra, String tipoCliente) {
        double desconto = obterDesconto(tipoCliente);
        return valorCompra - (valorCompra * desconto);
    }

    private static double obterDesconto(String tipoCliente) {
        if (tipoCliente.equalsIgnoreCase("VIP")) {
            return DESCONTO_VIP;
        }
        if (tipoCliente.equalsIgnoreCase("estudante")) {
            return DESCONTO_ESTUDANTE;
        }
        return 0;
    }

    private static void apresentarResumo(String nomeCliente, double valorCompra, double valorFinal) {
        IO.print("Cliente: " + nomeCliente);
        IO.print("\nValor da compra: " + valorCompra);
        IO.print("\nValor final: " + valorFinal);
    }
}
