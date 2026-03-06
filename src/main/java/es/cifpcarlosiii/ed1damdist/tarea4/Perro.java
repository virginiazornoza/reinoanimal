package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase perro que hereda de mamífero, se usa para crear el objeto perro
 * @autor Sergio Martínez Barreto
 * @version 1.0
 */
public class Perro extends Mamifero {

    /**
     * Método constructor por defecto, se usa para crear el objeto perro con nombre
     * @param nombre asigna el nombre del perro
     * @return nombre devuelve el nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Método para indicar que el perro debe dormir después de hacer ejercicio
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Método para indicar que el perro debe ladrar, para hacer su función de perro guardian
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Método para indicar que el perro de gruñir
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Método para relacionar un animal, con este animal.
     * @param p indica el animal elegido para relacionar.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

}
