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

    // calcula la multa
    public double calcularMulta(int hoy) {
        int diasTranscurridos = hoy - diaPrestamo;
        double m = 0;
        if (diasTranscurridos > 15) {
            m = (diasTranscurridos - 15) * 0.25;
            if (m > 5) {
                m = 5;
            }
        }
        return m;
    }
}
