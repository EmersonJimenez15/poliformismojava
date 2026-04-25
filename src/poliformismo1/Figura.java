package poliformismo1;

public class Figura {

	public double area() {
        return 0;
    }

    public static void main(String[] args) {
        Figura f = new Rectangulo(5, 4);
        System.out.println("Área: " + f.area());
    }
}

class Rectangulo extends Figura {
    double base, altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }

}
