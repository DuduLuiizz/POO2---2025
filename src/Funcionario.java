public class Funcionario {
    private String nome;

    public Funcionario() {}

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public boolean venderIngresso(Cliente cliente, Sessao sessao, String tipoIngresso) {
        if (sessao.estaAberta()) {
            Ingresso ingresso = new Ingresso(tipoIngresso, cliente, sessao);
            return sessao.adicionarIngresso(ingresso);
        }
        return false;
    }
}