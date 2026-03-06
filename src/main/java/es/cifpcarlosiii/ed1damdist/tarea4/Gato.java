package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase gato que hereda de mamífero, se usa para crear el objeto gato
 * @autor Sergio Martínez Barreto
 * @version 1.0
 */
public class Gato extends Mamifero {

    public int pelos;

    /**
     * Método constructor por defecto, se usa para crear el objeto gato con nombre
     * @param nombre
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Método para indicar que el gato duerme todo el día
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Método para indicar que el gato maulle.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Método para indicar el animal elegido para que se relacione con este gato
     * @param p indica el animal elegido para relacionar.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }
}
