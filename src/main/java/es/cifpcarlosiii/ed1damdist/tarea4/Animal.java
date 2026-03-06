package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase animal, se usa para crear el objeto animal, es la clase más alta de la que se hereda.
 * @autor Sergio Martínez Barreto
 * @version 1.0
 */
public class Animal {

    /**
     * Constructor por defecto, se usa para crear el objeto animal con nombre
     * @param nombre
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    private String nombre;

    /**
     * Método para indicar que el animal necesita comer para sobrevivir (mala costumbre que tenemos todos jeje)
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * Método para indicar que el animal necesita dormir
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Método para indicar que el animal se reproduzca
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Método para indicar el animal que se va ha relacionar con este animal
     * @param a
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Método para devolver la cadena "Perro{}"
     * @return
     */
    @Override
    public String toString() {
        return "Perro{}";
    }

    /**
     * Método para devolver el nombre del animal
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método para especificar el nombre del animal
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
