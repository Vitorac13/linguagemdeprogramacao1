public class ProdutoComDesconto extends Produto{

    private double percentualDesconto;

    public ProdutoComDesconto(String nome, double preco, float percentualDesconto){
        super(nome, preco);
        this.percentualDesconto = percentualDesconto;
    }

    public double getPercDesc(){
        return percentualDesconto;
    }

    @Override
    public double calcularPrecoFinal(){
        return getPreco() - getPreco() * percentualDesconto / 100;
    }

}