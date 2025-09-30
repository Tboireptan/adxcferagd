import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.ListIterator;

public class Biblioteca {

    String nome;
    ArrayList<Livro> listaLivros; // a array list criada
    public static int numLivrosDisponiveis; 

    // METODO SUGERIDO PELO CHAT IMPLEMENTADO NO CONSTRUTOR BIBLIOTECA PARECE TER RESOLVIDO O PROBLEMA
    public Biblioteca(String nome)  {
    this.nome = nome; // oque o this faz?
    this.listaLivros = new ArrayList<>(); // parece que isso aqui de alguma forma inicia essa array, vou precisar de explicacao pra isso depois
    }

    public void adicionarLivro(Livro livro) {
        listaLivros.add(livro); // quando foi que eu criei essa variavel????? (livro)
        // mensagem que ira anunciar a adicao do livro
        //JOptionPane.showMessageDialog(null, "o livro" + livro_1.titulo); por que dessa forma esta errada se a variavel livro_1 existe e a livro eu nunca criei?
        numLivrosDisponiveis ++; // oque isso faz (eu acho) toda vez que a array list adiciona o livro, esse negocio adiciona mais um
        JOptionPane.showMessageDialog(null, "o livro" + livro.titulo + "foi adicionado"); 
    }

    public void removerLivro(Livro livro) {
        listaLivros.remove(livro); // que cagada, pensei "se existe um add existe um remove"
        // mensagem que ira anunciar a adicao do livro
        numLivrosDisponiveis --;
        JOptionPane.showMessageDialog(null, "o livro" + livro.titulo + "foi removido");
    }

    public void listarTodosOsLivros() {
            ListIterator<Livro> iterator = listaLivros.listIterator(); // o iterator percorre todos os elementos da array list
            while (iterator.hasNext()) { // isso faz com que ele sempre imprima ate o final da array, e tipo (se o iterator tiver um proximo elemento, imprima o proximo)
                System.out.println("Os livros disponiveis sao" + iterator.next());
            }
            /* CODIGO SUGERIDO PELO CHAT GPT PARA SUBSTITUIR listarTodosOsLivros() (NAO UTILIZADO PQ EU TAMBEM NAO SEI COMO FUNCIONA )
            public void listarTodosOsLivros() {
            System.out.println("\n--- Livros na " + nome + " ---");
            for (Livro livro : listaLivros) {
                livro.exibirDetalhes();
                
            }
        } 
        for (Livro livro : listaLivros) {
            livro.exibirDetalhes();
            System.out.println(livro.livro_Titulo());
        }*/
    }   
    public static void getNumLivrosDisponiveis() {
        System.out.println("O NUMERO DE LIVROS DISPONIVEIS NO MOMENTO E " + numLivrosDisponiveis);
    }

}
