package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un mamífero.
 * Hereda de Animal y modifica algunos comportamientos.
 * @author virginiazornoza and Nuria.
 */
public class Mamifero extends Animal {
    /**
     * Constructor por parámetros que hereda de la clase Animal.
     * @param nombre nombre del animal.
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Acción de reproducirse de mamífero que sobreescribe la de Animal.
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Acción de relacionar de mamífero que sobreescribe la de Animal.
     * @param m animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
