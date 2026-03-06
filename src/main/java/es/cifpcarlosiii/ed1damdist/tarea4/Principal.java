package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase principal del proyecto que muestra la Herencia de la clase Animal al resto.
 * @author virginiazornosa and Nuria.
 */
public class Principal {
    /**
     * Metodo principal que indica la ejecución del programa.
     * @param args argumentos pasados por comandos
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


        Animal animal = new Animal("animalillo");

        Mamifero mamifero = new Mamifero("Mamif");

        Perro toby = new Perro("Ray");

        Gato isidoro = new Gato("Donna");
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
