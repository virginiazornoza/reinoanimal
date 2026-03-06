package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un perro.
 * Hereda de Mamifero y modifica sus comportamientos.
 * @author virginiazornoza and Nuria.
 */
public class Perro extends Mamifero

/**
 * Constructor con parámetros que hereda de Mamifero.
 * @param nombre nombre del Perro.
 */
{
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Sobreescribe la acción dormir para el perro.
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Acción que describe el ladrido del perro.
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Acción que describe el gruñido para el perro.
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Sobreescribe la acción de relacionar para el perro.
     * @param p animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
}

