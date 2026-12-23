public class Prestamo {

    private Libro libro;
    private Socio socio;
    private int diaPrestamo;

    public Prestamo(Libro libro, Socio socio, int diaPrestamo) {
        this.libro = libro;
        this.socio = socio;
        this.diaPrestamo = diaPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public int getDiaPrestamo() {
        return diaPrestamo;
    }

}
