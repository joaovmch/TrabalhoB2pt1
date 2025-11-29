import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void emprestarLivro(Usuario usuario, Livro livro) throws LivroIndisponivelException {
        if (!livro.isDisponivel()) {
            throw new LivroIndisponivelException("Livro já está emprestado.");
        }
        usuario.pegarLivro(livro);
    }

    public void devolverLivro(Usuario usuario) {
        usuario.devolverLivro();
    }
}
