import java.util.ArrayList;
import java.util.Scanner;

// Classe Livro
class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true; // por padrão, o livro está disponível
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        this.disponivel = false;
    }

    public void devolver() {
        this.disponivel = true;
    }

    @Override
    public String toString() {
        return (disponivel ? "[Disponível] " : "[Indisponível] ") + titulo + " - " + autor;
    }
}

// Classe Biblioteca
class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("📚 Livro adicionado com sucesso!");
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    public void emprestarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (livro.isDisponivel()) {
                    livro.emprestar();
                    System.out.println("✅ Livro emprestado!");
                } else {
                    System.out.println("⚠️ Livro já está emprestado!");
                }
                return;
            }
        }
        System.out.println("❌ Livro não encontrado.");
    }

    public void devolverLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (!livro.isDisponivel()) {
                    livro.devolver();
                    System.out.println("✅ Livro devolvido!");
                } else {
                    System.out.println("⚠️ Este livro já está disponível.");
                }
                return;
            }
        }
        System.out.println("❌ Livro não encontrado.");
    }
}

// Classe principal
public class SistemaBiblioteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcao;

        do {
            System.out.println("\n--- Menu Biblioteca ---");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Digite o título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Digite o autor: ");
                    String autor = sc.nextLine();
                    biblioteca.adicionarLivro(new Livro(titulo, autor));
                    break;
                case 2:
                    biblioteca.listarLivros();
                    break;
                case 3:
                    System.out.print("Digite o título do livro para emprestar: ");
                    String tituloEmprestar = sc.nextLine();
                    biblioteca.emprestarLivro(tituloEmprestar);
                    break;
                case 4:
                    System.out.print("Digite o título do livro para devolver: ");
                    String tituloDevolver = sc.nextLine();
                    biblioteca.devolverLivro(tituloDevolver);
                    break;
                case 0:
                    System.out.println("👋 Saindo do sistema...");
                    break;
                default:
                    System.out.println("⚠️ Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
