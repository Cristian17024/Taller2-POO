import java.util.ArrayList;
import java.util.Optional;

public class Catalogo {
    private String[] generos = {"Romántica", "Rock", "Metálica", "Ranchera"};
    private ArrayList<Melodia> misMelodias;

    public Catalogo() {
        misMelodias = new ArrayList<>();
    }

    public void agregarMelodia(Melodia melodia) {
        boolean existe = misMelodias.stream()
                .anyMatch(m -> m.getCantante().equalsIgnoreCase(melodia.getCantante())
                        && m.getAnioDeGrabacion() == melodia.getAnioDeGrabacion());
        if (existe) {
            System.out.println("Ya existe una melodía");
        } else {
            misMelodias.add(melodia);
            System.out.println("Melodía agregada correctamente.");
        }
    }

    public void eliminarMelodia(String nombre) {
        boolean eliminada = misMelodias.removeIf(m -> m.getNombre().equalsIgnoreCase(nombre));
        System.out.println(eliminada ? "Melodía eliminada." : "No se encontró la melodía.");
    }

    public Optional<Melodia> buscarMelodia(String nombre) {
        return misMelodias.stream()
                .filter(m -> m.getNombre().equalsIgnoreCase(nombre))
                .findFirst();
    }

    public void corregirMelodia(String nombre, String nuevoCantante, int nuevoAnio, double nuevoPrecio) {
        buscarMelodia(nombre).ifPresentOrElse(
                m -> {
                    m.setCantante(nuevoCantante);
                    m.setAnioDeGrabacion(nuevoAnio);
                    m.setPrecio(nuevoPrecio);
                    System.out.println("Melodía actualizada con éxito.");
                },
                () -> System.out.println("No se encontró la melodía para corregir.")
        );
    }
    public String getListaMelodias() {
        return misMelodias.stream()
                .map(Melodia::toString)
                .reduce("", (a, b) -> a + b + "\n");
    }

    public double getPrecioTotal() {
        return misMelodias.stream().mapToDouble(Melodia::getPrecio).sum();
    }
}
