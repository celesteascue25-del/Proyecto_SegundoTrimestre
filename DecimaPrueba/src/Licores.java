import java.time.LocalDate;

public class Licores extends Bebida {

    public Licores(String id, String nombre, LocalDate fechaVencimiento, int stock) {
        super(id, nombre, fechaVencimiento, stock);
    }

    @Override
    public String getTipo() {
        return "LICOR";
    }
}

