/* O que desenvolver:
 * 17. Crie a classe Produto com os atributos nome, quantidade (Integer) e preco (Double).
 * 18. Implemente um metodo que receba quantidade e preco como valores primitivos int e double
 *     e os armazene nos atributos Wrapper.
 * 19. Implemente um metodo calcularValorEstoque() que multiplique a quantidade pelo preco,
 *     realizando o unboxing quando necessario.
 * 20. Crie uma rotina que receba valores numericos como String e utilize metodos das classes
 *     Integer e Double para converte-los.
 * 21. Demonstre no codigo exemplos de autoboxing e autounboxing, identificando-os por comentarios.
 * 22. Compare dois objetos Integer usando equals() e explique por que nao se deve utilizar ==
 *     para comparar valores numericos de objetos.
 */

package III_Unidade_Revisao;

public class Questao4 {
    public static void main(String[] args) {
        String nome = IO.readln("Digite o nome do produto: ");
        String quantidadeTexto = IO.readln("Digite a quantidade: ");
        String precoTexto = IO.readln("Digite o preco: ");
        String descontoTexto = IO.readln("Digite o desconto ou deixe vazio: ");

        Produto produto = new Produto(nome);
        produto.definirValores(quantidadeTexto, precoTexto);
        produto.definirDesconto(descontoTexto);

        IO.print("Produto: " + produto.getNome());
        IO.print("\nQuantidade: " + produto.getQuantidade());
        IO.print("\nPreco: " + produto.getPreco());
        IO.print("\nValor em estoque: " + produto.calcularValorEstoque());

        Integer primeiro = 10;
        Integer segundo = 10;
        // equals() compara os valores. O operador == compara referencias dos objetos.
        IO.print("\nOs objetos Integer sao iguais? " + primeiro.equals(segundo));
    }
}

class Produto {
    private String nome;
    private Integer quantidade;
    private Double preco;
    private Double desconto;

    public Produto(String nome) {
        this.nome = nome;
    }

    public void definirValores(int quantidade, double preco) {
        this.quantidade = quantidade; // Autoboxing: int para Integer.
        this.preco = preco; // Autoboxing: double para Double.
    }

    public void definirValores(String quantidadeTexto, String precoTexto) {
        int quantidadeConvertida = Integer.parseInt(quantidadeTexto);
        double precoConvertido = Double.parseDouble(precoTexto);
        definirValores(quantidadeConvertida, precoConvertido);
    }

    public double calcularValorEstoque() {
        double valor = quantidade * preco; // Autounboxing: Integer e Double para primitivos.
        double percentualDesconto = desconto == null ? 0.0 : desconto;
        return valor - (valor * percentualDesconto / 100);
    }

    public void definirDesconto(String descontoTexto) {
        if (descontoTexto == null || descontoTexto.trim().isEmpty()) {
            desconto = null;
            return;
        }
        desconto = Double.parseDouble(descontoTexto);
    }

    public String getNome() {
        return nome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public Double getPreco() {
        return preco;
    }
}
