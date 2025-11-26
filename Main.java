import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Livro Odisseia = new Livro("Odisseia", true);
        Odisseia.Livro(); //livro1

        Pessoa Leticia = new Pessoa("Le", 0);
        Leticia.Leitor(); //pessoa1

        Emprestimo le = new Emprestimo(Leticia, Odisseia, LocalDate.of(2025, 11, 16));
        le.Emprestimo(); //pessoa1 aluga livro1

        Leticia.Leitor(); //qtd de livros alugando aumenta 1

        Pessoa Lais = new Pessoa("La", 2);
        Lais.Leitor(); //pessoa2

        Odisseia.Livro();

        Emprestimo la = new Emprestimo(Lais, Odisseia, LocalDate.of(2025, 11, 17));
        la.Emprestimo(); //pessoa2 tenta alugar livro1 mas não consegue

        le.devolverLivro(); //pessoa1 faz devolução

        Odisseia.Livro();

        la.Emprestimo();
        Lais.Leitor();

    }
}
