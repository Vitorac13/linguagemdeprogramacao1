/* O que desenvolver:
28. Crie uma classe CadastroUsuario com nome, e-mail e idade.
29. Implemente métodos separados para validar nome, e-mail e idade. Não concentre todas as
validações em um único método extenso.
30. Garanta que a idade seja positiva e que o nome não esteja vazio.
31. Organize a apresentação dos dados em um método específico.
32. Utilize nomes claros, evite duplicação e não espalhe números ou textos fixos sem significado pelo
código.
33. Trate entradas inválidas de maneira compreensível para quem utiliza o programa.
Desafio adicional:
Permita atualizar o e-mail e reutilize a validação já implementada, evitando duplicar código. */

package III_Unidade_Revisao;

public class Questao6 {
    public static void main(String[] args) {
        String nome = IO.readln("Nome: ");
        String email = IO.readln("E-mail: ");
        String idadeTexto = IO.readln("Idade: ");

        if (!CadastroUsuario.ehNumeroInteiro(idadeTexto)) {
            IO.print("Idade invalida. Digite um numero inteiro.");
            return;
        }

        CadastroUsuario usuario = new CadastroUsuario(nome, email,
                Integer.parseInt(idadeTexto));

        if (usuario.validarCadastro()) {
            usuario.apresentarDados();

            String novoEmail = IO.readln("Digite um novo e-mail ou deixe vazio: ");
            if (!novoEmail.trim().isEmpty()) {
                usuario.atualizarEmail(novoEmail);
                usuario.apresentarDados();
            }
        }
    }
}

class CadastroUsuario {
    private final String nome;
    private String email;
    private final int idade;

    public CadastroUsuario(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public boolean validarCadastro() {
        return validarNome() && validarEmail() && validarIdade();
    }

    private boolean validarNome() {
        if (nome == null || nome.trim().isEmpty()) {
            IO.print("Nome invalido. O nome nao pode ficar vazio.");
            return false;
        }
        return true;
    }

    private boolean validarEmail() {
        return validarEmail(email);
    }

    private boolean validarEmail(String emailInformado) {
        if (emailInformado == null || !emailInformado.contains("@")
                || emailInformado.trim().isEmpty()) {
            IO.print("E-mail invalido.");
            return false;
        }
        return true;
    }

    public boolean atualizarEmail(String novoEmail) {
        if (!validarEmail(novoEmail)) {
            return false;
        }
        email = novoEmail;
        IO.print("\nE-mail atualizado com sucesso.");
        return true;
    }

    private boolean validarIdade() {
        if (idade <= 0) {
            IO.print("Idade invalida. A idade deve ser positiva.");
            return false;
        }
        return true;
    }

    public void apresentarDados() {
        IO.print("Cadastro realizado com sucesso.");
        IO.print("\nNome: " + nome);
        IO.print("\nE-mail: " + email);
        IO.print("\nIdade: " + idade);
    }

    public static boolean ehNumeroInteiro(String texto) {
        if (texto == null || texto.isEmpty()) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
