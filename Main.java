import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Comprobacion comp = new Comprobacion();
        int op;

        do {
            System.out.println("1. Agregar melodía");
            System.out.println("2. Eliminar melodía");
            System.out.println("3. Mostrar melodías");
            System.out.println("4. Buscar melodía");
            System.out.println("5. Corregir melodía");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> comp.capturarMelodia();
                case 2 -> comp.eliminarMelodia();
                case 3 -> comp.mostrarMelodias();
                case 4 -> comp.buscarMelodia();
                case 5 -> comp.corregirMelodia();
                case 6 -> System.out.println("Saliendo del programa");
                default -> System.out.println("Opción inalida.");
            }
        } while (op != 6);
    }
}
