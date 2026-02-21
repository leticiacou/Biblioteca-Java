import java.util.ArrayList;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String senha;
    public ArrayList<String> historico = new ArrayList<>();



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
