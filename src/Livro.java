import java.time.LocalDate;

public class Livro {
    private String titulo;
    private LocalDate publicacao;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, LocalDate publicacao, String autor, boolean disponivel) {
        this.titulo = titulo;
        this.publicacao = publicacao;
        this.autor = autor;
        this.disponivel = disponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String getAutor() {
        return autor;
    }

    public LocalDate getPublicacao() {
        return publicacao;
    }
}
