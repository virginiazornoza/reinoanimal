package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase Principal, se usa para representar un esquema del reino animal.
 * @autor Sergio Martínez Barreto
 * @versión 1.0
 */
public class Principal {

    /**
     * Método principal de la aplicación, sin esté método la aplicación no funciona
     * @param args (no utilizados)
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

        /**
         * Variable del tipo animal
         */
        Animal animal = new Animal("Pintitas");

        /**
         * Variable del tipo mamifero
         */
        Mamifero mamifero = new Mamifero("Pintitas");

        /**
         * Variable del tipo perro
         */
        Perro toby = new Perro("Pinitas");

        /**
         * Variable del tipo gato
         */
        Gato isidoro = new Gato("Pintitas");
        isidoro.pelos = 4;

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.pelos);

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
