public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    //construtor
    public Emprestimo(Livro livro, Usuario usuario){
        this.livro = livro;
        this.usuario = usuario;
    }
    //getters
    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    //métodos
    public String toString(){
        return "Empréstimo - Livro: " + livro.getTitulo() + ", Usuário: " + usuario.getNome();
    }
}
