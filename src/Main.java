public class Main {

    public static void main(String[] argumentos) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Municipal de Xabia");

        Libro libroQuijote = new Libro("El Quijote", "Miguel de Cervantes", "978-84-376-0494-7", 1605);
        Libro libroSombraDelViento = new Libro("La sombra del viento", "Carlos Ruiz Zafon", "978-84-08-04364-5", 2001);
        Libro libroManolitoGafotas = new Libro("Manolito Gafotas", "Elvira Lindo", "978-84-204-4808-1", 1994);
        Libro libroDragonDeXabia = new Libro("El dragon de Xabia", "Marta Sendra", "978-84-123-4567-0", 2025);
        Libro libroCodigoLimpio = new Libro("Codigo limpio", "Robert C. Martin", "978-84-415-3210-6", 2012);
        Libro libroMaresDeLaMarinaAlta = new Libro("Mares de la Marina Alta", "Pere Llorca", "978-84-999-0001-2", 2026);
        biblioteca.addLibro(libroQuijote);
        biblioteca.addLibro(libroSombraDelViento);
        biblioteca.addLibro(libroManolitoGafotas);
        biblioteca.addLibro(libroDragonDeXabia);
        biblioteca.addLibro(libroCodigoLimpio);
        biblioteca.addLibro(libroMaresDeLaMarinaAlta);

        Socio sociaAna = new Socio("Ana", "Garcia Pons", "11111111A", "600111222", "ana@correo.es", 34);
        Socio socioLeo = new Socio("Leo", "Marti Ferrer", "22222222B", "600333444", "leo@correo.es", 11);
        Socio sociaNuria = new Socio("Nuria", "Bolufer Vives", "33333333C", "600555666", "nuria@correo.es", 52);
        biblioteca.addSocio(sociaAna);
        biblioteca.addSocio(socioLeo);
        biblioteca.addSocio(sociaNuria);

        double total = 0;
        biblioteca.prestar(libroQuijote, sociaAna, 1);
        biblioteca.prestar(libroManolitoGafotas, socioLeo, 5);
        biblioteca.prestar(libroQuijote, sociaNuria, 9);
        total = total + biblioteca.devolver(libroQuijote, 20);
        biblioteca.prestar(libroCodigoLimpio, sociaAna, 22);
        biblioteca.prestar(libroDragonDeXabia, socioLeo, 24);
        biblioteca.prestar(libroMaresDeLaMarinaAlta, socioLeo, 25);
        total = total + biblioteca.devolver(libroManolitoGafotas, 40);
        total = total + biblioteca.devolver(libroSombraDelViento, 41);
        System.out.println("Recaudado en multas: " + total);

        Libro buscado = biblioteca.buscarPorTitulo("La sombra del viento");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getTitulo() + " de " + buscado.getAutor());
            biblioteca.prestar(buscado, sociaNuria, 42);
        }

        biblioteca.informe(50);
    }
}
