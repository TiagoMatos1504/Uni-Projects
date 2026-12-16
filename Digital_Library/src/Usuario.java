public class Usuario {
    //atributos
    private String nome;
    private int id;
    private int emprestimosRealizados;
    //construtor
    public Usuario(String nome, int id){
        this.nome = nome;
        this.id = id;
        emprestimosRealizados = 0;
    }
    //getters
    public String getNome() {
        return nome;
    }
    public int getId() {
        return id;
    }
    public int getEmprestimosRealizados(){
        return emprestimosRealizados;
    }
    //setters
    public void setEmprestimosRealizados(int emprestimosRealizados){
        this.emprestimosRealizados = emprestimosRealizados;
    }
    //métodos
    public String toString(){
        return "Usuario: " + nome + ", ID: " + id + ", Emprestimos Realizados: " + emprestimosRealizados;
    }
}
