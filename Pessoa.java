public class Pessoa {
    protected String nome;
    protected int livrosEmPosse;

    public Pessoa(String nomeLeitor, int livrosEmPosse) {
        this.nome = nomeLeitor;
        this.livrosEmPosse = livrosEmPosse;
    }

    public String getNomeLeitor() {
        return this.nome;
    } public void setNomeLeitor(String nome) {
        this.nome = nome;}

    public int getLivrosEmPosse() {
        return this.livrosEmPosse;
    }

    public void setLivrosEmPosse() {
        this.livrosEmPosse -= 1;
    }

    public void Leitor(){
        System.out.println("Nome: "+this.nome);
        System.out.println("Livros em posse no momento: "+this.livrosEmPosse+"\n");
    }
}
