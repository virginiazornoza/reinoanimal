package tarea4;

/**
 * Clase Mamifero, extiende Animal.
 * Los mamiferos tienen reproduccion vivipara.
 */
public class Mamifero extends Animal {

    public Mamifero() {
    }

    /**
     * Constructor con nombre
     * @param nombre nombre del mamifero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /** Reproduccion vivipara */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /** Se relaciona con otro mamifero */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}