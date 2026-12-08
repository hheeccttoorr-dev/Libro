// Clase de prueba
public class TestLibro {
    public static void main(String[] args) {

        // Dos objetos distintos con los mismos datos
        Libro libro1 = new Libro("El Quijote", "Cervantes", 1605);
        Libro libro2 = new Libro("El Quijote", "Cervantes", 1605);
        System.out.println(libro1);

        // == compara si las dos variables apuntan al MISMO objeto (da false)
        System.out.println("libro1 == libro2: " + (libro1 == libro2));

        // equals() compara el CONTENIDO, según lo hemos sobrescrito (da true)
        System.out.println("libro1.equals(libro2): " + libro1.equals(libro2));

        // Comparaciones especiales
        System.out.println("libro1.equals(null): " + libro1.equals(null));
        System.out.println("libro1.equals(\"El Quijote\"): " + libro1.equals("El Quijote"));
        System.out.println("libro1.equals(libro1): " + libro1.equals(libro1));

        // hashCode() sirve para que HashSet y HashMap localicen los objetos.
        // Si dos objetos son iguales con equals, deben tener el mismo hashCode.
        System.out.println("Mismo hashCode: " + (libro1.hashCode() == libro2.hashCode()));
    }
}
