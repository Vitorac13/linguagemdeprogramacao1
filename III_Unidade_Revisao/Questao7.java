/* O que desenvolver:
34. Crie uma interface FormaPagamento com um método processarPagamento(double valor).
35. Implemente as classes PagamentoCartao, PagamentoPix e PagamentoBoleto, cada uma
responsável por sua própria forma de processar o pagamento.
36. Crie a classe ProcessadorPagamento, que deve receber uma implementação de FormaPagamento
e solicitar o processamento, sem depender diretamente das classes concretas.
37. Demonstre o funcionamento com pelo menos duas formas de pagamento.
38. Explique, com base no código, como a solução atende aos princípios SRP, OCP e DIP.
Desafio adicional:
Implemente uma nova forma de pagamento sem modificar o código da classe ProcessadorPagamento.
Explique por que isso demonstra o princípio aberto/fechado. */

package III_Unidade_Revisao;

public class Questao7 {
    public static void main(String[] args) {
        double valor = Double.parseDouble(IO.readln("Valor do pagamento: "));
        ProcessadorPagamento processador = new ProcessadorPagamento();

        processador.processar(new PagamentoCartao(), valor);
        processador.processar(new PagamentoPix(), valor);
        processador.processar(new PagamentoBoleto(), valor);
        processador.processar(new PagamentoCarteiraDigital(), valor);
    }
}

interface FormaPagamento {
    void processarPagamento(double valor);
}

class PagamentoCartao implements FormaPagamento {
    @Override
    public void processarPagamento(double valor) {
        IO.print("Pagamento de " + valor + " processado no cartao.\n");
    }
}

class PagamentoPix implements FormaPagamento {
    @Override
    public void processarPagamento(double valor) {
        IO.print("Pagamento de " + valor + " processado no Pix.\n");
    }
}

class PagamentoBoleto implements FormaPagamento {
    @Override
    public void processarPagamento(double valor) {
        IO.print("Pagamento de " + valor + " processado no boleto.\n");
    }
}

// Nova forma adicionada sem alterar a classe ProcessadorPagamento.
class PagamentoCarteiraDigital implements FormaPagamento {
    @Override
    public void processarPagamento(double valor) {
        IO.print("Pagamento de " + valor + " processado na carteira digital.\n");
    }
}

class ProcessadorPagamento {
    public void processar(FormaPagamento formaPagamento, double valor) {
        formaPagamento.processarPagamento(valor);
    }
}
