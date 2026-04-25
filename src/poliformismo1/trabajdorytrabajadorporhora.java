package poliformismo1;

public class trabajdorytrabajadorporhora {

	public double calcularPago() {
        return 0;
    }

    public static void main(String[] args) {
        trabajadorytrabajadorporhora t = new trabajadorporhora(40, 50);
        System.out.println("Pago: " + t.calcularPago());
    }
}

class trabajadorporhora extends trabajadorytrabajadorporhora {

    double horas, pagoHora;

    public trabajadorporhora(double horas, double pagoHora) {
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularPago() {
        return horas * pagoHora;
    }
}