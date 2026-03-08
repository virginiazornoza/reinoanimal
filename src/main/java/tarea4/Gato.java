package tarea4;

/**
 * Clase Gato, extiende Mamifero.
 * Tiene el atributo pelos encapsulado.
 */
public class Gato extends Mamifero {

    private int pelos;

    public Gato() {
    }

    /**
     * Constructor con nombre
     * @param nombre nombre del gato
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /** @return numero de pelos */
    public int getPelos() {
        return pelos;
    }

    /** @param pelos numero de pelos del gato */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    /** El gato duerme mucho */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el dia durmiendo");
    }

    /** El gato maulla */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /** Se relaciona con otro animal */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }
}