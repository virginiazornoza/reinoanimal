package es.cifpcarlosiii.ed1damdist.tarea4;

public class Animal {

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    private String nombre;

    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    @Override
    public String toString() {
        return "Perro{}";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
