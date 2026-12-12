import java.util.Map;

public class Libro extends MaterialBiblioteca implements Prestable {
    private String autor;
    private boolean disponible;

    public Libro(String codigo, String titulo, int anioPublicacion, int paginas, String autor, boolean disponible) {
        super(codigo, titulo, anioPublicacion, paginas);
        this.autor = autor;
        this.disponible = disponible;
    }

    public String getAutor() {

        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String tipo() {

        return "Libro";
    }

    @Override
    public boolean prestar() {
        boolean puedePrestar = disponible;
        disponible = false;
        return puedePrestar;
    }

    @Override
    public boolean devolver() {
        boolean puedeDevolver = !disponible;
        disponible = true;
        return puedeDevolver;
    }

    @Override
    public boolean estaDisponible() {
        return disponible;
    }

    @Override
    public String ficha() {
        String estado = Map.of(
                true, "Disponible",
                false, "Prestado"
        ).get(disponible);

        return String.format(
                "Tipo: %-8s | Código: %-10s | Año: %04d | Págs: %d | Título: %s | Autor: %s | Estado: %s",
                tipo(), getCodigo(), getAnioPublicacion(), getPaginas(), getTitulo(), autor, estado
        );
    }
}

