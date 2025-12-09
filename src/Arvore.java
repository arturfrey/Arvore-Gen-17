public class Arvore{

    private Pessoa pessoa;
    private Pessoa pai;
    private Pessoa mae;

    public Arvore(Pessoa pessoa, Pessoa pai, Pessoa mae) {
        this.pessoa = pessoa;
        this.pai = pai;
        this.mae = mae;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public Pessoa getPai() {
        return pai;
    }

    public Pessoa getMae() {
        return mae;
    }

    @Override
    public String toString() {
        return "Arvore genealógica de " + getPessoa() + ": pai=" + getPai() + ", mãe=" + getMae();
    }
}
