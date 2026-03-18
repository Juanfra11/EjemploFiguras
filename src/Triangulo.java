public class Triangulo {
    public int lado1;
    public int lado2;
    public int lado3;

    public Triangulo(int lado1, int lado2, int lado3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }
    public double calcularArea(){
        double s= lado1*lado2*lado3/2;
        return Math.sqrt(s);
    }
}
