package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase mamífero que hereda de animal, se usa para crear el objeto mamífero
 * @autor Sergio Martínez Barreto
 * @version 1.0
 */
public class Mamifero extends Animal {

    /**
     * Método constructor por defecto, se usa para crear el objeto mamífero con nombre
     * @param nombre asigna el nombre del mamífero
     * @return nombre devuelve el nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Método reproducir, se usa para indicar si la reproducción es vivípara
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Método relacionar, sirve para indicar el animal que se va ha reproducir con animal al que hace la llamada
     * @param m indica el animal elegido para relacionar.
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
