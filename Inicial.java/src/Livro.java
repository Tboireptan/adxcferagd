import javax.swing.JOptionPane;

public class Livro {
    String titulo;
    String autor;
    int anoPublicacao;
    Boolean disp;
    public static int livrosCriados; 

    public String livro_Titulo() {
        return titulo;
    }
    public String livro_Autor() {
        return autor;
    }
    public int livro_Year() {
        return anoPublicacao;
    }
    public Boolean livro_Disp() {
        return disp;
    }
    public void CadastroLivro() {
        titulo = JOptionPane.showInputDialog(null,"insira o nome do livro");
        autor = JOptionPane.showInputDialog(null, "insira o autor");
        anoPublicacao = Integer.parseInt(JOptionPane.showInputDialog("quando este livro foi publicado?"));
        disp = true;
        livrosCriados ++;
    }
   /*  SUGESTAO DO CHAT GPT PARA SUBSTITUIR O METODO CadastroLivro() (NAO SESRA USADA POR QUE EU NAO ENTENDI, MAS VOU TENTAR IMLEMENTAR ESTE ESTILO NO CONSTRUTO BIBLIOTECA())
        public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disp = true;
        livrosCriados++;
    }*/
    
    public void emprestar() {
        if (disp == true) {
            JOptionPane.showMessageDialog(null, "este livro esta disponivel para emprestimo");
            this.disp = false; // acho que o this faz com que o comando a ser executadomse refira a variavel
            Biblioteca.numLivrosDisponiveis --; // isso faz com que o numero de livros diminua toda vez que um livro e emprestado
        } else {
            JOptionPane.showMessageDialog(null, "este livro nao esta disponivel para emprestimo");
        }
    }  
    public void devolver() {
        if (!disp) {
            JOptionPane.showMessageDialog(null, "livro devolvido");
            this.disp = true; // vou adicionar o this aqui pra ver se muda alguma coisa no final
            Biblioteca.numLivrosDisponiveis ++;
        } else {
            JOptionPane.showMessageDialog(null, "este livro ja esta disponivel");
        }
    } 
    public void exibirDetalhes() {
        String status = disp ? "Disponível" : "Emprestado"; //  <----- esta parte o chat quem fez, oque a iterrogacao faz?
        System.out.println("Titulo: " + titulo + " Autor: " + autor + " Ano de publicacao: " + anoPublicacao + " Disponibilidade "  + status);
    }

   public static int getTotalLivrosCriados() {
    // deve ser estatico pois acessa uma variavel estatica
    return livrosCriados;
   }
}