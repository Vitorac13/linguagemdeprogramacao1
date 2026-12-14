/*1. Crie a classe externa Contato, com os atributos nome e telefone.
2. Dentro de Contato, crie uma classe interna chamada InformacaoAdicional, com os atributos
endereco e observacao.
3. A classe interna deve possuir um método exibirDados() que apresente os dados da informação
adicional e também o nome do contato, acessando-o diretamente.
4. Crie os métodos necessários para cadastrar e exibir os dados. No programa principal, instancie um
Contato e, a partir dele, instancie InformacaoAdicional.
5. Demonstre que a classe interna consegue acessar o atributo nome da classe externa.
Desafio adicional:
Acrescente um segundo contato, cada um com sua própria informação adicional, e explique por que
cada objeto interno está associado a um objeto Contato. */

package III_Unidade_Revisao;

public class Questao1 {
    public static void main(String[] args) {

        Contato contato = new Contato("Vitor", "77988998899");
        Contato.InformacaoAdicional info = contato.new InformacaoAdicional("Rua A, n 123", "Casa em frente a praca");

        Contato contato2 = new Contato("Joao", "77911221122");
        Contato.InformacaoAdicional info2 = contato2.new InformacaoAdicional("Rua C, n 321", "Casa atras da praca");

        info.exibirDados();
        info2.exibirDados();
    }
}

class Contato {
    private String nome;
    private String telefone;

    public Contato(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    class InformacaoAdicional {
        private String endereco;
        private String observacao;

        public InformacaoAdicional(String endereco, String observacao) {
            this.endereco = endereco;
            this.observacao = observacao;
        }

        public void exibirDados() {
            System.out.println("Nome: " + nome);
            System.out.println("Telefone: " + telefone);
            System.out.println("Endereco: " + endereco);
            System.out.println("Observacao: " + observacao);
        }
    }
}