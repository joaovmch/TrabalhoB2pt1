import java.time.LocalDateTime;

public class Usuario {
    private String nome;
    private LocalDateTime datalocacao;
    private Livro emprestado;

    public Usuario(String nome) {
        this.nome = nome;
        this.datalocacao = null;
        this.emprestado = null;
    }

    public String getNome() {
        return nome;
    }

    public Livro getEmprestado() {
        return emprestado;
    }

    public void pegarLivro(Livro livro) {
        this.emprestado = livro;
        this.datalocacao = LocalDateTime.now();
        livro.setDisponivel(false);
    }

    public void devolverLivro() {
        if (emprestado != null) {
            emprestado.setDisponivel(true);
            emprestado = null;
            datalocacao = null;
        }
    }
}
