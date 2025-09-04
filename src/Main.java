import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Cinema {
        private List<Sala> salas;

        public Cinema() {
            this.salas = new ArrayList<>();
        }

        public Cinema(List<Sala> salas) {
            this.salas = salas;
        }

        public List<Sala> getSalas() {
            return salas;
        }

        public void setSalas(List<Sala> salas) {
            this.salas = salas;
        }
    }
}