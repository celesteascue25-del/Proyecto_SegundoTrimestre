import java.time.LocalDate;

public abstract class Bebida {

    protected String id;
    protected String nombre;
    protected int stock;
    protected LocalDate fechaVencimiento;

    public Bebida(String id, String nombre, LocalDate fechaVencimiento, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.fechaVencimiento = fechaVencimiento;
        this.stock = stock;
    }

    // Método abstracto (polimorfismo)
    public abstract String getTipo();

    // Getters y setters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public String toString() {
        return "Tipo: " + getTipo() +
               "\nID: " + id +
               "\nNombre: " + nombre +
               "\nStock: " + stock +
               "\nFecha de vencimiento: " + fechaVencimiento;
    }
}

