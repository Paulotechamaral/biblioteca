package model;

import exception.LivroIndisponivelException;

import java.time.LocalDate;


public class Emprestimo {

    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo, LocalDate dataDevolucao){
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public static Emprestimo realizarEmprestimo(Livro livro, Usuario usuario) throws LivroIndisponivelException{
        if (!livro.isDisponivel()){
            throw new LivroIndisponivelException("O livro" + livro.getTitulo() + " ja esta emprestado");
        }
        livro.setDisponivel(false);

        return new Emprestimo(
                livro,
                usuario,
                LocalDate.now(),
                LocalDate.now().plusDays(7)
        );
    }


    public Livro getLivro(){
        return livro;
    }

    public Usuario getUsuario(){
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    @Override
    public String toString(){
        return livro.getTitulo() + " | " +
                usuario.getNome() + " | " +
                "De: " + dataEmprestimo + "até: " + dataDevolucao;
    }
}
