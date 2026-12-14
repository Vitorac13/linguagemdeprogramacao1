/* O que desenvolver:
39. Modele um sistema com diferentes tipos de funcionários: FuncionarioHorista e
FuncionarioAssalariado.
40. Crie uma abstração comum para os funcionários e defina operações coerentes com o que todos os
tipos realmente podem fazer.
41. Implemente o cálculo da remuneração de cada tipo de funcionário de acordo com sua regra.
42. Evite colocar em uma única classe condicionais extensas para identificar o tipo de funcionário.
43. Crie uma classe responsável por emitir um resumo de pagamento, utilizando a abstração em vez de
depender das classes concretas.
44. Explique como sua solução aplica SRP, OCP, LSP e DIP. Caso algum princípio não se aplique
diretamente, justifique.
Desafio adicional:
Acrescente um terceiro tipo de funcionário, por exemplo comissionado, procurando evitar alterações
desnecessárias nas classes existentes. */

package III_Unidade_Revisao;

public class Questao8 {
    public static void main(String[] args) {
        Funcionario horista = new FuncionarioHorista("Ana", 160, 25.0);
        Funcionario assalariado = new FuncionarioAssalariado("Carlos", 4000.0);
        Funcionario comissionado = new FuncionarioComissionado("Joao", 10000.0, 0.05);
        ResumoPagamento resumo = new ResumoPagamento();

        resumo.emitir(horista);
        resumo.emitir(assalariado);
        resumo.emitir(comissionado);
    }
}

abstract class Funcionario {
    private final String nome;

    protected Funcionario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double calcularRemuneracao();
}

class FuncionarioHorista extends Funcionario {
    private final int horasTrabalhadas;
    private final double valorPorHora;

    public FuncionarioHorista(String nome, int horasTrabalhadas, double valorPorHora) {
        super(nome);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;
    }

    @Override
    public double calcularRemuneracao() {
        return horasTrabalhadas * valorPorHora;
    }
}

class FuncionarioAssalariado extends Funcionario {
    private final double salarioMensal;

    public FuncionarioAssalariado(String nome, double salarioMensal) {
        super(nome);
        this.salarioMensal = salarioMensal;
    }

    @Override
    public double calcularRemuneracao() {
        return salarioMensal;
    }
}

class FuncionarioComissionado extends Funcionario {
    private final double valorVendas;
    private final double percentualComissao;

    public FuncionarioComissionado(String nome, double valorVendas,
            double percentualComissao) {
        super(nome);
        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularRemuneracao() {
        return valorVendas * percentualComissao;
    }
}

class ResumoPagamento {
    public void emitir(Funcionario funcionario) {
        IO.print("Funcionario: " + funcionario.getNome());
        IO.print("\nRemuneracao: " + funcionario.calcularRemuneracao() + "\n");
    }
}
