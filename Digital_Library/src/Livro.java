public class Livro{
    //Atributos
    private String titulo;
    private String autor;
    private int id;
    private int emprestimos;
    //construtor
    public Livro(String titulo, String autor, int id){
        this.titulo = titulo;
        this.autor = autor;
        this.id = id;
        emprestimos = 0;
    }
    //getters
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public int getId() {
        return id;
    }
    public int getEmprestimos(){
        return emprestimos;
    }
    //setters
    public void setEmprestimos(int emprestimos){
        this.emprestimos = emprestimos;
    }
    //métodos
    public String toString(){
        return "Livro: " + titulo + ", Autor: " + autor + ", ID: " + id + ", Vezes emprestado: " + emprestimos;
    }
}