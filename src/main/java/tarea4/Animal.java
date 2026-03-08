package tarea4;

/**
 * Clase Animal, representa un animal del reino animal.
 */
public class Animal {

    /** nombre del animal */
    private String nombre;

    public Animal() {
    }

    /**
     * Constructor con nombre
     * @param nombre nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /** @return nombre del animal */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre a asignar */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** El animal come */
    void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }

    /** El animal duerme */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /** El animal se reproduce */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /** El animal se relaciona con otro
     * @param a animal con el que se relaciona
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Muestra los datos del animal
     * @return cadena con el nombre
     */
    public String toString() {
        return "Animal: " + nombre;
    }
}