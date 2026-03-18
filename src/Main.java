public class Main {
    public static void main(String[] args) {



        Circulo c = new Circulo(2,"Circulo 1");
        Rectangulo r = new Rectangulo(3,4,"Cuadrado 1");
        Triangulo t = new Triangulo(1,2,3,"Triangulo 1");

        System.out.println(c.calcularPerimetro());
        System.out.println(c.calcularArea());
        c.dibujar();
        c.mostrarCirculo();

        System.out.println(r.calcularPerimetro());
        System.out.println(r.calcularArea());
        r.dibujar();
        r.mostrarCuadrado();

        System.out.println(t.calcularPerimetro());
        System.out.println(t.calcularArea());
        t.dibujar();
        t.mostrarTriangulo();

    }
}