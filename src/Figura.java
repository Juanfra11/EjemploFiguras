public abstract class Figura {
    public String nombre;

    protected Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public void mostrar() {
        System.out.println("\n Nombre: " + nombre);
        System.out.printf("Area:" + calcularArea());
        System.out.printf("Perimetro:" + calcularPerimetro());
    }
}
