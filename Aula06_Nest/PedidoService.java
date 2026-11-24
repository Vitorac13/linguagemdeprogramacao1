// Boas Práticas de Desenvolvimento - O que e? Como funciona? Como usar?
// CLean code
// S.O.L.I.D.

// Inner Class
// Nested Class

// Local Class
// Method Local Inner Class

public class PedidoService {

    public void processar() {
        final double taxa = 0.1;    // Variavel constante por padrao (nem precisa do final)

        class ItemCalculado {
            private String nome;
            private double valorBase;
            private double valorFinal;

            ItemCalculado(String nome, double valorBase){
                this.nome = nome;
                this.valorFinal = valorBase + (valorBase * taxa);
            }

            void exibir() {
                IO.println(nome + " : " + valorFinal);
            }
        }        

        ItemCalculado ic = new ItemCalculado("Teclado", 200);
        ic.exibir();

    }

    public static void main(String[] args) {

        PedidoService ps = new PedidoService();
        ps.processar();

       public void 

    }

}