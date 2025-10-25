public class Melodia {
    private String nombre;
    private String compositor;
    private String genero;
    private String cantante;
    private int anioDeGrabacion;
    private double precio;
    private String formato;

    public Melodia(String nombre, String compositor, String genero, String cantante, int anioDeGrabacion, double precio, String formato) {
        this.nombre = nombre;
        this.compositor = compositor;
        this.genero = genero;
        this.cantante = cantante;
        this.anioDeGrabacion = anioDeGrabacion;
        this.precio = precio;
        this.formato = formato;
    }

    public String getNombre() { return nombre; }
    public String getCompositor() { return compositor; }
    public String getGenero() { return genero; }
    public String getCantante() { return cantante; }
    public int getAnioDeGrabacion() { return anioDeGrabacion; }
    public double getPrecio() { return precio; }
    public String getFormato() { return formato; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCompositor(String compositor) { this.compositor = compositor; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setCantante(String cantante) { this.cantante = cantante; }
    public void setAnioDeGrabacion(int anioDeGrabacion) { this.anioDeGrabacion = anioDeGrabacion; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setFormato(String formato) { this.formato = formato; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, %s, %d) $%.2f [%s]",
                nombre, compositor, genero, cantante, anioDeGrabacion, precio, formato);
    }
}
