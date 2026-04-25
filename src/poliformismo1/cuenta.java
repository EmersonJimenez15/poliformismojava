package poliformismo1;

public class cuenta {

	double saldo;

    public cuenta(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Saldo: " + saldo);
    }

    public static void main(String[] args) {
        cuenta c = new cuentaAhorro(1000); // 👈 aquí está el polimorfismo
        c.depositar(500);
    }
}
class cuentaAhorro extends cuenta {

    public cuentaAhorro(double saldo) {
        super(saldo);
    }

    @Override
    public void depositar(double monto) {
        double interes = monto * 0.05;
        saldo += monto + interes;
        System.out.println("Saldo con interés: " + saldo);
    }

}