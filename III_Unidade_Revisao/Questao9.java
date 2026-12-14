/*O que desenvolver:
45. Crie as classes Livro, Usuario e Emprestimo, com atributos e métodos adequados.
46. Dentro de Emprestimo, crie uma classe interna ItemEmprestimo para representar os dados de cada
livro incluído no empréstimo. Ela deve conseguir acessar informações do empréstimo externo
quando necessário.
47. Utilize tipos Wrapper em pelo menos dois atributos apropriados, por exemplo Integer para
quantidade de dias ou Double para multa. Demonstre conversão ou boxing/unboxing em algum
ponto do sistema.
48. Implemente funcionalidades para cadastrar livros, registrar empréstimos, registrar devoluções e
consultar a situação de um livro.
49. Organize o código com métodos de responsabilidade bem definida, nomes significativos, constantes
e validações.
50. Utilize pelo menos uma interface ou classe abstrata para separar uma responsabilidade que possa
variar, como cálculo de multa ou regra de notificação.
51. Apresente um exemplo de execução que demonstre um empréstimo e sua devolução.
Desafio adicional:
Implemente uma regra de multa por atraso e permita alterar essa regra sem precisar reescrever a lógica
central de empréstimos. */

package III_Unidade_Revisao;

import java.util.ArrayList;

public class Questao9 {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(new SemMulta());
        biblioteca.alterarRegraMulta(new MultaPorAtraso(2.0));
        Livro livro = new Livro("O Hobbit");
        Usuario usuario = new Usuario("Maria");

        biblioteca.cadastrarLivro(livro);
        Emprestimo emprestimo = biblioteca.registrarEmprestimo(usuario, livro);

        IO.print("Situacao durante o emprestimo: " + biblioteca.consultarSituacao(livro));
        IO.print("\nMulta por 3 dias de atraso: " + biblioteca.calcularMulta(3));
        biblioteca.registrarDevolucao(emprestimo);
        IO.print("\nSituacao apos a devolucao: " + biblioteca.consultarSituacao(livro));
    }
}

class Livro {
    private final String titulo;
    private boolean disponivel = true;

    public Livro(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void marcarEmprestado() {
        disponivel = false;
    }

    public void marcarDisponivel() {
        disponivel = true;
    }
}

class Usuario {
    private final String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

interface RegraMulta {
    double calcularMulta(int diasAtraso);
}

class SemMulta implements RegraMulta {
    @Override
    public double calcularMulta(int diasAtraso) {
        return 0.0;
    }
}

class MultaPorAtraso implements RegraMulta {
    private final double valorPorDia;

    public MultaPorAtraso(double valorPorDia) {
        this.valorPorDia = valorPorDia;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso * valorPorDia;
    }
}

class Emprestimo {
    private static final int PRAZO_EM_DIAS = 7;
    private final Usuario usuario;
    private final ArrayList<ItemEmprestimo> itens = new ArrayList<>();
    private final RegraMulta regraMulta;
    private Integer diasPrazo = PRAZO_EM_DIAS; // Wrapper com autoboxing.
    private boolean devolvido;

    public Emprestimo(Usuario usuario, RegraMulta regraMulta) {
        this.usuario = usuario;
        this.regraMulta = regraMulta;
    }

    public void adicionarLivro(Livro livro) {
        if (!livro.isDisponivel()) {
            IO.print("O livro ja esta emprestado.");
            return;
        }
        livro.marcarEmprestado();
        itens.add(new ItemEmprestimo(livro));
    }

    public void devolver() {
        for (ItemEmprestimo item : itens) {
            item.devolverLivro();
        }
        devolvido = true;
        IO.print("\nEmprestimo de " + usuario.getNome() + " devolvido.");
    }

    public double calcularMulta(int diasAtraso) {
        return regraMulta.calcularMulta(diasAtraso);
    }

    public Integer getDiasPrazo() {
        return diasPrazo;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    class ItemEmprestimo {
        private final Livro livro;

        ItemEmprestimo(Livro livro) {
            this.livro = livro;
        }

        void devolverLivro() {
            livro.marcarDisponivel();
            IO.print("\nLivro devolvido: " + livro.getTitulo()
                    + " (prazo: " + diasPrazo + " dias)");
        }
    }
}

class Biblioteca {
    private final ArrayList<Livro> livros = new ArrayList<>();
    private RegraMulta regraMulta;

    public Biblioteca(RegraMulta regraMulta) {
        this.regraMulta = regraMulta;
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public Emprestimo registrarEmprestimo(Usuario usuario, Livro livro) {
        Emprestimo emprestimo = new Emprestimo(usuario, regraMulta);
        emprestimo.adicionarLivro(livro);
        return emprestimo;
    }

    public void registrarDevolucao(Emprestimo emprestimo) {
        emprestimo.devolver();
    }

    public void alterarRegraMulta(RegraMulta novaRegra) {
        regraMulta = novaRegra;
    }

    public double calcularMulta(int diasAtraso) {
        return regraMulta.calcularMulta(diasAtraso);
    }

    public String consultarSituacao(Livro livro) {
        return livro.isDisponivel() ? "disponivel" : "emprestado";
    }
}
