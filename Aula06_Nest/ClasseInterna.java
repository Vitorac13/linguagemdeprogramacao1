public class ClasseInterna {

    private String nome;
    private int valor;
/*
    public ClasseInterna(){

    }*/

    public ClasseInterna(String nome, int valor){
        this.nome = nome;
        this.valor = valor;
    }

    class Dentro{
        public void imprimir(){
            IO.println(nome);
        }    
    }

    public static void main(String[] args){

        ClasseInterna c = new ClasseInterna("classe1", 5);
        ClasseInterna.Dentro d = c.new Dentro();
        ClasseInterna.Dentro d2 = new ClasseInterna("aaa", 2).new Dentro();
        d.imprimir();
        d2.imprimir();

    }

}