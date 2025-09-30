public class App {
    public static void exibirStatusGlobal() {
        System.out.println(Livro.livrosCriados); // como a variavel livrosCriados e local, pra imprimila voce deve colocar o local onde ela se encontra (eu acho)
    }
    public static void main(String[] args) throws Exception {
        Biblioteca Bibliotech = new Biblioteca("Bibliotech"); // nome da biblioteca
        Livro Livro_1 = new Livro(); // cadastrando um livro
        Livro_1.CadastroLivro(); // adicionando os detlahes do livro cadastrado
            
        Livro Livro_2 = new Livro(); // cadastrando outro livro
        Livro_2.CadastroLivro(); // adicionando os detlahes do livro cadastrado    

        // adicionando os livros a biblioteca
        Bibliotech.adicionarLivro(Livro_1); // adicionando o primeiro livro
        Bibliotech.adicionarLivro(Livro_2); // adicionando o segundo livro  

        // essa parte aqui e a que vai listar todos os livros dentro da variavel bibliotech
        Bibliotech.listarTodosOsLivros();

        // deixando um livro emprestado pra ficar diferente a mensagem de disponibilidade
        Livro_1.emprestar();
        Livro_1.exibirDetalhes();

        Biblioteca.getNumLivrosDisponiveis();

        // OBS, ESTA PARTE DA MAIN FOI A QUE EU MAIS USEI O CHAT PRA TENTAR ENTENDER OQUE FAZER, MAS AS OBSERVCOES FEITAS FORAM TOTALMENTE MINHAS
    }
}
