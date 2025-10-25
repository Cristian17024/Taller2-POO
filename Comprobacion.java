import java.util.Scanner;

public class Comprobacion {
    private Scanner leer = new Scanner(System.in);
    private Catalogo catalogo = new Catalogo();

    public void capturarMelodia() {
        System.out.println("Ingrese los datos de la melodía:");
        System.out.print("Nombre: ");
        String nombre = leer.nextLine();
        System.out.print("Compositor: ");
        String compositor = leer.nextLine();
        System.out.print("Género: ");
        String genero = leer.nextLine();
        System.out.print("Cantante: ");
        String cantante = leer.nextLine();
        System.out.print("Año de grabación: ");
        int anio = leer.nextInt();
        System.out.print("Precio: ");
        double precio = leer.nextDouble();
        leer.nextLine(); // limpiar buffer
        System.out.print("Formato: ");
        String formato = leer.nextLine();

        catalogo.agregarMelodia(new Melodia(nombre, compositor, genero, cantante, anio, precio, formato));
    }

    public void eliminarMelodia() {
        System.out.print("Ingrese el nombre de la melodía a eliminar: ");
        String nombre = leer.nextLine();
        catalogo.eliminarMelodia(nombre);
    }

    public void mostrarMelodias() {
        System.out.println("Catálogo de melodías:");
        System.out.println(catalogo.getListaMelodias());
        System.out.println("Precio " + catalogo.getPrecioTotal());
    }

    public void buscarMelodia() {
        System.out.print("Ingrese el nombre: ");
        String nombre = leer.nextLine();
        catalogo.buscarMelodia(nombre)
                .ifPresentOrElse(
                        m -> System.out.println("Datos: " + m),
                        () -> System.out.println("Melodía no encontrada.")
                );
    }

    public void corregirMelodia() {
        System.out.print("Ingrese el nombre de la melodía a corregir: ");
        String nombre = leer.nextLine();
        System.out.print("Nuevo cantante: ");
        String cantante = leer.nextLine();
        System.out.print("Nuevo año: ");
        int anio = leer.nextInt();
        System.out.print("Nuevo precio: ");
        double precio = leer.nextDouble();
        leer.nextLine();

        catalogo.corregirMelodia(nombre, cantante, anio, precio);
    }
}
