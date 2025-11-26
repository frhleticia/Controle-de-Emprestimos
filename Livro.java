public class Livro {
    private String titulo;
    private boolean disponibilidade;

    public Livro(String titulo, boolean disponibilidade) {
        this.titulo = titulo;
        this.disponibilidade = disponibilidade;
    }

    public boolean getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void Livro() {
        System.out.println("Nome: " + this.titulo);
        System.out.println("Disponível: " + this.disponibilidade + "\n");
    }
}