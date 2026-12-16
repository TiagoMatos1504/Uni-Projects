import java.util.ArrayList;
public class Biblioteca {
    //atributos
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;
    //construtor
    public Biblioteca(){
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }
    //getters
    public ArrayList<Livro> getLivros() {
        return livros;
    }
    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }
    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
    //métodos
    public void cadastrarLivro(Livro livro){
        livros.add(livro);
    }
    public void cadastrarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }
    public void listarLivros(){
        if(livros.isEmpty()){
            System.out.println("Nenhum livro cadastrado.");
        }else{
            System.out.println("Livros cadastrados:");
            for(Livro livro : livros){
                System.out.println(livro);
            }
        }
    }
    public void listarUsuarios(){
        if(usuarios.isEmpty()){
            System.out.println("Nenhum usuário cadastrado.");
        }else{
            System.out.println("Usuários cadastrados:");
            for(Usuario usuario : usuarios){
                System.out.println(usuario);
            }
        }
    }
    public void realizarEmprestimo(Livro livro, Usuario usuario){
        int numeroDeEmprestimos = livro.getEmprestimos();
        numeroDeEmprestimos ++;
        livro.setEmprestimos(numeroDeEmprestimos);
        int numeroDeEmprestimosUsuario = usuario.getEmprestimosRealizados();
        numeroDeEmprestimosUsuario ++;
        usuario.setEmprestimosRealizados(numeroDeEmprestimosUsuario);
        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimos.add(emprestimo);
        livros.remove(livro);
    }
    public void realizarDevolução(int id){
        for(Emprestimo emprestimo : emprestimos){
            if(emprestimo.getLivro().getId() == id){
                livros.add(emprestimo.getLivro());
                emprestimos.remove(emprestimo);
                System.out.println("Livro Devolvido!");
            }
            else{
                System.out.println("Não existe nenhum empréstimo para este Livro");
            }
        }
    }
    public void listarEmprestimos(){
        if(emprestimos.isEmpty()){
            System.out.println("Nenhum empréstimo realizado.");
        }else{
            System.out.println("Empréstimos realizados:");
            for(Emprestimo emprestimo : emprestimos){
                System.out.println(emprestimo);
            }
        }
    }
    public void procurarLivroPorTitulo(String titulo){
        if(livros.isEmpty()){
            System.out.println("Ainda não existem livros cadastrados!");
        }
        else{
            for(Livro livro : livros){
                if(livro.getTitulo().equalsIgnoreCase(titulo)){
                    System.out.println("Este Livro Existe!");
                    System.out.println(livro);
                    return;
                }
            }
            System.out.println("Este livro não existe");
        }
    }
    public void removerLivro(int id){
        Livro livro = getLivroById(id);
        if(livro == null){
            System.out.println("Livro não encontrado.");
        }
        else{
            livros.remove(livro);
        }
    }
    public void showStats(){
        System.out.println("***ESTATÍSTICAS***");
        System.out.println("Número de Livros: " + livros.size());
        System.out.println("Número de Usuários: " + usuarios.size());
        System.out.println("Número de Livros Emprestados: " + emprestimos.size());
    }
    public void showStatsUser(int id){
        for(Usuario usuario : usuarios){
            if(usuario.getId() == id){
                System.out.println("***ESTATÍSTICAS PESSOAIS***");
                System.out.println(usuario);
            }
            else{
                System.out.println("Id do utilizador não encontrado.");
            }
        }
    }
    public void showStatsLivro(int id){
        for(Livro livro : livros){
            if(livro.getId() == id){
                System.out.println("***ESTATÍSTICAS DO LIVRO***");
                System.out.println(livro);
            }
            else{
                System.out.println("Id do livro não encontrado.");
            }
        }
    }
    //métodos auxiliares
    public boolean existeLivro(int id){
        for(Livro livro : livros){
            if(livro.getId() == id){
                return true;
            }
        }
        return false;
    }
    public boolean existeUsuario(int id){
        for(Usuario usuario : usuarios){
            if(usuario.getId() == id){
                return true;
            }
        }
        return false;
    }
    public Livro getLivroById(int id){
        for(Livro livro : livros){
            if(livro.getId() == id){
                return livro;
            }
        }
        return null;
    }
    public Usuario getUsuarioById(int id){
        for(Usuario usuario : usuarios){
            if(usuario.getId() == id){
                return usuario;
            }
        }
        return null;
    }
}