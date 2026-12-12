public class Revista extends MaterialBiblioteca {
    private int numero;
    private String periodicidad;

    public Revista(String codigo, String titulo, int anioPublicacion, int paginas, int numero, String periodicidad) {
        super(codigo, titulo, anioPublicacion, paginas);
        this.numero = numero;
        this.periodicidad = periodicidad;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    @Override
    public String tipo() {
        return "Revista";
    }

    @Override
    public String ficha() {
        return String.format(
                "Tipo: %-8s | Código: %-10s | Año: %04d | Págs: %d | Título: %s | Periodicidad: %s | Número: #%d | Estado: No prestable",
                tipo(), getCodigo(), getAnioPublicacion(), getPaginas(), getTitulo(), periodicidad, numero
        );
    }
}



