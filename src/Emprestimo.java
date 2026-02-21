import java.util.Date;

public class Emprestimo {
    private int usuarioId;
    private int livroId;
    private Date dataEmprestimo;

    public Emprestimo(int usuarioId, int livroId, Date dataEmprestimo) {
        this.usuarioId = usuarioId;
        this.livroId = livroId;
        this.dataEmprestimo = dataEmprestimo;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getLivroId() {
        return livroId;
    }
}
