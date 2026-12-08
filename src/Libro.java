import java.util.Objects;

// Clase Libro con toString, equals y hashCode
public class Libro {

    private String titulo;
    private String autor;
    private int anio;

    // Constructor
    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    // Muestra la información del libro
    @Override
    public String toString() {
        return "Libro: " + titulo + ", " + autor + " (" + anio + ")";
    }

    // Dos libros son iguales si tienen el mismo título, autor y año
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;    // es el mismo objeto
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;   // es null o no es un Libro
        }
        Libro otro = (Libro) obj;
        return anio == otro.anio
                && Objects.equals(titulo, otro.titulo)
                && Objects.equals(autor, otro.autor);
    }

    // Genera un número a partir de los mismos atributos que usa equals
    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor, anio);
    }
}
