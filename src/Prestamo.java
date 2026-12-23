public class Prestamo {

    private Libro libro;
    private Socio socio;
    private int d;

    public Prestamo(Libro libro, Socio socio, int d) {
        this.libro = libro;
        this.socio = socio;
        this.d = d;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public int getD() {
        return d;
    }

    // calcula la multa
    public double calc(int hoy) {
        int x = hoy - d;
        double m = 0;
        if (x > 15) {
            m = (x - 15) * 0.25;
            if (m > 5) {
                m = 5;
            }
        }
        return m;
    }
}
