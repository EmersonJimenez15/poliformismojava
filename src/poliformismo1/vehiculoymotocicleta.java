package poliformismo1;

public class vehiculoymotocicleta {

	public void encender() {
        System.out.println("Vehículo encendido");
    }

    public static void main(String[] args) {
        vehiculoymotocicleta v = new motocicleta();
        v.encender();
    }
}

class motocicleta extends vehiculoymotocicleta {

    @Override
    public void encender() {
        System.out.println("Motocicleta encendida");
    }
}
