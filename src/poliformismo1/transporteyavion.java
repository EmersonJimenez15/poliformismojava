package poliformismo1;

public class transporteyavion {

	public void moverse() {
        System.out.println("El transporte se mueve");
    }

    public static void main(String[] args) {
        transporteyavion t = new avion();
        t.moverse();
    }
}

class avion extends transporteyavion {

    @Override
    public void moverse() {
        System.out.println("El avión vuela");
    }
}
