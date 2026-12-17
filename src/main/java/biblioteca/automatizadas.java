package biblioteca;

public class automatizadas {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        System.out.println("pruebas automatizadas de la biblioteca");
        biblioteca.agregar("Don Quijote de la Mancha", "La celestina");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");
        System.out.println("listado de libros");
        for (Libro libro : biblioteca.listar()) {
            String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
            System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
        }
    }
}
