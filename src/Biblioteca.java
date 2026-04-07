import model.Emprestimo;
import model.Livro;
import model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public List<Livro> getLivros(){
        return livros;
    }

    public List<Usuario> getUsuarios(){
        return usuarios;
    }

    public List<Emprestimo> getEmprestimos(){
        return emprestimos;
    }
}
