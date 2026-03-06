package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa un animal.
 * Tiene métodos comunes como comer, dormir, relacionarse y reproducirse.
 * @author virginiazornoza and Nuria.
 */
public class Animal {
    /**
     * Atributo que representa al nombre Animal.
     */
   private String nombre;

    /**
     * Constructor por parámetros de la clase Animal.
     * @param nombre nombre del animal.
     */
   public Animal (String nombre){
       this.nombre = nombre;
   }

    /**
     * Devuelve el nombre del animal.
     * @return nombre del animal
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del animal
     * @param nombre nuevo nombre del animal.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Acción de comer del animal.
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * Acción de dormir del animal.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Acción de reproducir del animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Acción de relacionar del animal
     * @param a animal con el que se relaciona.
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.nombre);
    }

    /**
     * Representación por texto del animal.
     * @return devuelve el nombre del animal.
     */

    @Override
    public String toString() {
        return this.nombre;
    }
}
