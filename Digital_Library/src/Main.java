import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        int opcao;
        Scanner scan = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        do {
            System.out.println("****BIBLIOTECA DIGITAL*****");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Cadastrar Usuario");
            System.out.println("3 - Listar Livros");
            System.out.println("4 - Listar Usuarios");
            System.out.println("5 - Realizar Empréstimo");
            System.out.println("6 - Realizar Devolução");
            System.out.println("7 - Listar Livros Emprestados");
            System.out.println("8 - Procurar Livro por Título");
            System.out.println("9 - Remover Livro");
            System.out.println("10 - Estatísticas");
            System.out.println("11 - Estatísticas Pessoais");
            System.out.println("12 - Estatísticas de Livros");
            System.out.println("13 - Sair");
            System.out.print("Digite a opção desejada: ");
            opcao = scan.nextInt();
            scan.nextLine(); // Limpar o buffer do scanner
            while(opcao < 1 || opcao > 13){
                System.out.print("Opção inválida! Digite novamente: ");
                opcao = scan.nextInt();
                scan.nextLine(); // Limpar o buffer do scanner
            }
            switch(opcao){
                case 1:
                    System.out.print("Digite o título do livro: ");
                    String titulo = scan.nextLine();
                    System.out.print("Digite o autor do livro: ");
                    String autor = scan.nextLine();
                    System.out.print("Digite o ID do livro: ");
                    int idLivro = scan.nextInt();
                    if(biblioteca.existeLivro(idLivro)){
                        System.out.println("Livro com esse ID já existe. Cadastro não realizado.");
                    }
                    else{
                        scan.nextLine(); // Limpar o buffer do scanner
                        Livro livro = new Livro(titulo, autor, idLivro);
                        biblioteca.cadastrarLivro(livro);
                    }
                    break;
                case 2:
                    System.out.print("Digite o nome do usuário: ");
                    String nome = scan.nextLine();
                    System.out.print("Digite o ID do usuário: ");
                    int idUsuario = scan.nextInt();
                    if(biblioteca.existeUsuario(idUsuario)){
                        System.out.println("Usuário com esse ID já existe. Cadastro não realizado.");
                    }
                    else{
                        scan.nextLine(); // Limpar o buffer do scanner
                        Usuario usuario = new Usuario(nome, idUsuario);
                        biblioteca.cadastrarUsuario(usuario);
                    }
                    break;
                case 3:
                    biblioteca.listarLivros();
                    break;
                case 4:
                    biblioteca.listarUsuarios();
                    break;
                case 5:
                    if(biblioteca.getLivros().isEmpty() || biblioteca.getUsuarios().isEmpty()){
                        System.out.println("Não é possível realizar empréstimo. Cadastre livros e usuários primeiro.");
                        break;
                    }
                    else{
                        System.out.print("Digite o ID do livro a ser emprestado: ");
                        int idLivroEmprestimo = scan.nextInt();
                        scan.nextLine(); // Limpar o buffer do scanner
                        System.out.print("Digite o ID do usuário: ");
                        int idUsuarioEmprestimo = scan.nextInt();
                        scan.nextLine(); // Limpar o buffer do scanner
                        if(biblioteca.existeLivro(idLivroEmprestimo) && biblioteca.existeUsuario(idUsuarioEmprestimo)){
                            Livro livroEmprestimo = biblioteca.getLivroById(idLivroEmprestimo);
                            Usuario usuarioEmprestimo = biblioteca.getUsuarioById(idUsuarioEmprestimo);
                            biblioteca.realizarEmprestimo(livroEmprestimo, usuarioEmprestimo);
                            System.out.println("Empréstimo realizado com sucesso!");
                        } else {
                            System.out.println("Livro ou usuário não encontrado.");
                        }
                        break;
                    }
                case 6:
                    System.out.println("Id do livro que pretende devolver:");
                    int id = scan.nextInt();
                    scan.nextLine(); //Limpeza de buffer do Scanner
                    biblioteca.realizarDevolução(id);
                    break;
                case 7:
                    biblioteca.listarEmprestimos();
                    break;
                case 8:
                    System.out.print("Título do Livro: ");
                    String nomeLivro = scan.nextLine();
                    biblioteca.procurarLivroPorTitulo(nomeLivro);
                    break;
                case 9:
                    System.out.print("Insira o Id do livro que pretende remover: ");
                    int livroId = scan.nextInt();
                    scan.nextLine();//Limpeza de buffer do scanner
                    biblioteca.removerLivro(livroId);
                    break;
                case 10:
                    biblioteca.showStats();
                    break;
                case 11:
                    System.out.println("Id do Usuário: ");
                    int idUsuarioExpecifico = scan.nextInt();
                    biblioteca.showStatsUser(idUsuarioExpecifico);
                    break;
                case 12:
                    System.out.println("Id do Livro: ");
                    int idLivroExpecifico = scan.nextInt();
                    biblioteca.showStatsLivro(idLivroExpecifico);
                    break;
                case 13:
                    System.out.println("A saír...");
                    break;
            }
        } while(opcao != 13);
        scan.close();
    }
}