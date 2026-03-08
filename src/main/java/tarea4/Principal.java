package tarea4;

/**
 * Clase principal del proyecto, hace uso de las clases del reino animal
 */
public class Principal {

    /**
     * Metodo main
     * @param args argumentos
     */
    public static void main(String[] args) {

/*
Esquema de clases de reino-animal
                  Animal
                    |
                    |
                Mamifero
                /       \
               /         \
          Perro          Gato
*/

        Animal animal = new Animal("Aguila");

        Mamifero mamifero = new Mamifero("Lobo");

        Perro toby = new Perro("Toby");

        Gato isidoro = new Gato("Isidoro");
        isidoro.setPelos(4);

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");
                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");
                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }
    }
}