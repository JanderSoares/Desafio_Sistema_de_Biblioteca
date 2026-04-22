public abstract class Pessoa {
    private long idPessoa;
    private String nome;

    public Pessoa(long idPessoa, String nome) {
        this.idPessoa = idPessoa;
        this.nome = nome;
    }

    public long getIdPessoa() {
        return idPessoa;
    }

    public void setIdPessoa(long idPessoa) {
        this.idPessoa = idPessoa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String toStringPessoa() {
        return "idPessoa=" + idPessoa +
                ", nome=" + nome;
    }

    public int duracao(){
        return 0;
    }
}
