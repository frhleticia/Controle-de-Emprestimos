import java.time.LocalDate;

public class Emprestimo {
    private LocalDate dataRetirada;
    private Pessoa pessoa;
    private Livro livro;

    public Emprestimo(Pessoa pessoa, Livro livro, LocalDate dataRetirada) {
        this.pessoa = pessoa;
        this.livro = livro;
        this.dataRetirada = dataRetirada;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public void devolverLivro (){
        this.pessoa.setLivrosEmPosse();
        this.livro.setDisponibilidade(true);
        System.out.println(this.pessoa.nome + " fez a devolução do livro no dia " + this.dataRetirada + ". Agora " + this.livro.getTitulo() + " está disponível.\n");
    }

    public void Emprestimo() {
            if (this.livro.getDisponibilidade()) {
                this.pessoa.livrosEmPosse += 1;
                System.out.println(this.pessoa.nome + " pega " + this.livro.getTitulo() + " emprestado.");
                this.livro.setDisponibilidade(false);
                System.out.println("Data do empréstimo: " + this.dataRetirada + ".");
                System.out.println("Data da devolução: " + this.dataRetirada.plusDays(14) + ".\n");
            } else {
                System.out.println(this.pessoa.nome + " não pode realizer o empréstimo pois " + this.livro.getTitulo() + " não está disponível.\n");
            }
    }
}