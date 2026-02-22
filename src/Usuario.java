import java.util.HashSet;
import java.util.Set;

public class Usuario {
    private final int id;
    private final String nome;
    private final String email;
    private final String senha;
//    public ArrayList<String> historico = new ArrayList<>();

//    o set serve pra atribuir um elemento a uma lista apenas uma vez,
//    ele não permite duplicatas, no cenario de uma biblioteca é interessante

    public Set<String> historico = new HashSet<>();

    public <historico> Usuario(int id, String nome, String email, String senha, String historico) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        String historico1 = historico;
    }

    public int getId(){
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Livro addHistorico(Livro livro) {
        this.historico.add(String.valueOf(livro.getTitulo()));
        return livro;
    }

}
