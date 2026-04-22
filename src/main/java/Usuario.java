public class Usuario extends Pessoa{
    private String email;
    private String tipo;

    public Usuario(long idPessoa, String nome, String email, String tipo) {
        super(idPessoa, nome);
        this.email = email;
        this.tipo = tipo;
    }

    @Override
    public int duracao() {
        if(this.tipo.equals("Aluno")){
            return 7;
        }else{
            return 14;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Usuario{" + toStringPessoa() +
                ", email=" + email +
                ", tipo=" + tipo + '}';
    }
}
