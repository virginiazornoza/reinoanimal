package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa un gato.
 * Hereda de Mamifero y modifica algunos de sus comportamientos y añade atributo pelos.
 * @author virginiazornoza and Nuria.
 */
public class Gato extends Mamifero {
    /**
     * Atributo que representa el número de los pelos del gato.
     */
    private int pelos;

    /**
     * Constructor con parámetros que hereda del Mamifero.
     * @param nombre nombre del gato
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Metodo que devuelve el número de los pelos del gato
     * @return número de pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Metodo que modifica el número de los pelos del gato.
     * @param pelos parámetro del nuevo número de pelos del gato
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    /**
     * Sobreescribe la acción de dormir para el gato
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Acción de como maúlla el gato.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Sobreescribe la acción de relacionarse para el gato.
     * @param p animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

}
