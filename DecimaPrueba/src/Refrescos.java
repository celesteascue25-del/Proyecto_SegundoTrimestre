import java.time.LocalDate;

public class Refrescos extends Bebida {

    public Refrescos(String id, String nombre, LocalDate fechaVencimiento, int stock) {
        super(id, nombre, fechaVencimiento, stock);
    }

    @Override
    public String getTipo() {
        return "REFRESCO";
    }
}

