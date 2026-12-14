/*6. Crie a classe Aplicacao com os atributos nomeAplicacao e versao.
7. Dentro dela, crie uma classe interna estática chamada ConfiguracaoPadrao, com constantes para o
tema padrão e o idioma padrão.
8. Crie também uma classe interna não estática chamada Sessao, com o atributo usuario e um método
exibirResumo() que mostre o usuário e o nome da aplicação.
9. No programa principal, acesse os dados de ConfiguracaoPadrao sem criar um objeto Aplicacao.
10. Crie um objeto Aplicacao e, a partir dele, crie um objeto Sessao. Exiba o resumo da sessão.
11. Registre, em comentários ou em um pequeno texto, a diferença observada na instanciação das
duas classes internas.
Desafio adicional:
Acrescente à classe ConfiguracaoPadrao um método que exiba todas as configurações disponíveis. */

package III_Unidade_Revisao;

public class Questao2 {
    public static void main(String[] args) {
        Aplicacao aplicacao = new Aplicacao("WhatsApp", "2.0");
        Aplicacao.Sessao sessao = aplicacao.new Sessao("Vitor");
        sessao.exibirResumo();
        Aplicacao.ConfiguracaoPadrao.exibirConfiguracoes();
    }
}

class Aplicacao {
    private String nomeAplicacao;
    private String versao;

    public Aplicacao(String nomeAplicacao, String versao){
        this.nomeAplicacao = nomeAplicacao;
        this.versao = versao;
    }

    static class ConfiguracaoPadrao {
        private static final String temaPadrao = "Claro";
        private static final String idiomaPadrao = "Portugues";

        public static void exibirConfiguracoes(){
            System.out.println("Tema: " + temaPadrao);
            System.out.println("Idioma: " + idiomaPadrao);
        }
    }

    class Sessao {
        private String usuario;

        public Sessao(String usuario){
            this.usuario = usuario;
        }
        
        public void exibirResumo(){
            System.out.println("Nome da Aplicacao: " + nomeAplicacao);
            System.out.println("Versao: " + versao);
            System.out.println("Usuário: " + usuario);
        }
    }
}

/*
 * A classe ConfiguracaoPadrao é estática, portanto pode ser acessada
 * diretamente pelo nome da classe Aplicacao, sem precisar criar
 * um objeto da classe externa.
 *
 * Já a classe Sessao não é estática, então precisa estar associada
 * a um objeto Aplicacao para ser instanciada. Além disso, consegue
 * acessar diretamente os atributos da classe externa.
 */
