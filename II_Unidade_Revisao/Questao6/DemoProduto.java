public class DemoProduto{

    public static void main(String[] args){

        Produto[] produto = new Produto[3];

        produto[0] = new Produto("Refrigerante", 9.50);
        produto[1] = new ProdutoComDesconto("Café", 12.0, 5);
        produto[2] = new Produto("Atum", 7.20);

        System.out.println("Produto: " + produto[1].getNome());
        System.out.println("Preço: R$ " + produto[1].calcularPrecoFinal());

    }

}