import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Gestion_Productos {

    protected int opcion;
    protected Scanner sc = new Scanner(System.in);
    protected ArrayList<Bebida> lista = new ArrayList<>();

    protected void mostrarMenu() {
        System.out.println("== MENÚ DE OPCIONES ==");
        System.out.println("1.- Agregar Productos");
        System.out.println("2.- Modificar Productos");
        System.out.println("3.- Eliminar Productos");
        System.out.println("4.- Mostrar Productos");
        System.out.println("5.- Mostrar Productos Vencidos");
        System.out.println("6.- Mostrar Productos Vigentes");
        System.out.println("0.- Salir");
    }

    protected void iniciarPrograma() {
        do {
            mostrarMenu();
            System.out.print("Selecciona la opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            menuOpciones(opcion);
        } while (opcion != 0);
    }

    protected void menuOpciones(int opcion) {
        switch (opcion) {
            case 1 : agregarProductos();
            break;
            case 2: modificarProductos();
            break;
            case 3 : eliminarProductos();
            break;
            case 4 : mostrarProductos();
            break;
            case 5 : mostrarProductosVencidos();
            break;
            case 6 : mostrarProductosVigentes();
            break;
            case 0 : System.out.println("*** Programa finalizado ***");
            default : System.out.println("*** Opción incorrecta ***");
        }
    }

    protected boolean existeBebida(String id) {
        for (Bebida b : lista) {
            if (b.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    protected void agregarProductos() {

        System.out.print("Dime el ID: ");
        String id = sc.nextLine();

        if (!existeBebida(id)) {

            System.out.print("Dime el nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Tipo (1 = Licor, 2 = Refresco): ");
            int tipo = sc.nextInt();
            sc.nextLine();

            System.out.print("Dime el stock: ");
            int stock = sc.nextInt();
            sc.nextLine();

            System.out.print("Dime la fecha de vencimiento (YYYY-MM-DD): ");
            LocalDate fechaVencimiento = LocalDate.parse(sc.nextLine());

            Bebida b;

            if (tipo == 1) {
                b = new Licores(id, nombre, fechaVencimiento, stock);
            } else {
                b = new Refrescos(id, nombre, fechaVencimiento, stock);
            }

            lista.add(b);
            System.out.println("*** Producto guardado correctamente ***");

        } else {
            System.out.println("*** El producto ya existe ***");
        }
    }

    protected void modificarProductos() {

        System.out.print("Dime el ID: ");
        String id = sc.nextLine();

        for (int i = 0; i < lista.size(); i++) {

            Bebida b = lista.get(i);

            if (b.getId().equals(id)) {

                System.out.print("Nuevo nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Nuevo stock: ");
                int stock = sc.nextInt();
                sc.nextLine();

                System.out.print("Nueva fecha de vencimiento (YYYY-MM-DD): ");
                LocalDate fecha = LocalDate.parse(sc.nextLine());

                System.out.print("Nuevo tipo (1 = Licor, 2 = Refresco): ");
                int tipo = sc.nextInt();
                sc.nextLine();

                Bebida nuevaBebida;

                if (tipo == 1) {
                    nuevaBebida = new Licores(id, nombre, fecha, stock);
                } else {
                    nuevaBebida = new Refrescos(id, nombre, fecha, stock);
                }

            
                lista.set(i, nuevaBebida);

                System.out.println("*** Producto modificado correctamente ***");
                return;
            }
        }

        System.out.println("*** Producto no encontrado ***");
    }

    protected void eliminarProductos() {

        System.out.print("Dime el ID: ");
        String id = sc.nextLine();

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId().equals(id)) {
                lista.remove(i);
                System.out.println("*** Producto eliminado correctamente ***");
                return;
            }
        }
        System.out.println("*** Producto no encontrado ***");
    }

    protected void mostrarProductos() {
    	 boolean hay = false;
    	for (Bebida b : lista) {
            System.out.println("============");
            System.out.println(b);
           hay=true;
            }
    	 if (!hay) {
             System.out.println("*** No hay productos disponibles ***");
        }
    }
    	
    protected void mostrarProductosVencidos() {
        LocalDate hoy = LocalDate.now();
        boolean hay = false;

        for (Bebida b : lista) {
            if (b.getFechaVencimiento().isBefore(hoy)) {
                System.out.println("============");
                System.out.println(b);
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("*** No hay productos vencidos ***");
        }
    }

    protected void mostrarProductosVigentes() {
        LocalDate hoy = LocalDate.now();
        boolean hay = false;

        for (Bebida b : lista) {
            if (!b.getFechaVencimiento().isBefore(hoy)) {
                System.out.println("============");
                System.out.println(b);
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("*** No hay productos vigentes ***");
        }
    }
}

