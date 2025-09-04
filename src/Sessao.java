import java.util.ArrayList;
import java.util.List;

public class Sessao {
    private Filme filme;
    private Sala sala;
    private String horario;
    private List<Ingresso> ingressos;

    public Sessao() {
        this.ingressos = new ArrayList<>();
    }

    public Sessao(Filme filme, Sala sala, String horario) {
        this.filme = filme;
        this.sala = sala;
        this.horario = horario;
        this.ingressos = new ArrayList<>();
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public List<Ingresso> getIngressos() {
        return ingressos;
    }

    public void setIngressos(List<Ingresso> ingressos) {
        this.ingressos = ingressos;
    }

    public int getCapacidadeMaxima() {
        return sala.getCapacidade();
    }


    public boolean estaAberta() {

        return true;
    }

    public boolean adicionarIngresso(Ingresso ingresso) {
        if (ingressos.size() < getCapacidadeMaxima() && estaAberta()) {
            ingressos.add(ingresso);
            return true;
        }
        return false;
    }
}