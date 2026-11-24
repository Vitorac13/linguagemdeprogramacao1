public class Uni {
    private String nome;

    public Uni(){

    }

    public Uni(String nome) {
        this.nome = nome;
    }

    class Departamento {
        private String nome;

        public Departamento (String nome){
            this.nome = nome;
        }

        void exibirInformacoes(){
            IO.println(Uni.this.nome); // nome da Universidade
            IO.println(this.nome); // nome do Departamento
        }
    }

    void main() {

        Uni uesb = new Uni("Uesb");
        Uni.Departamento dcte = uesb.new Departamento("Dcte");
        dcte.exibirInformacoes();
    }

}