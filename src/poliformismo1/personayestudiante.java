package poliformismo1;

public class personayestudiante {

	String nombre;

    public personayestudiante(String nombre) {
        this.nombre = nombre;
    }

    public void presentarse() {
        System.out.println("Hola, soy " + nombre);
    }

    public static void main(String[] args) {
        personayestudiante p = new estudiante("Ana", "2025-001", "Ingeniería");
        p.presentarse();
    }
}

class estudiante extends personayestudiante {

    String carnet, carrera;

    public estudiante(String nombre, String carnet, String carrera) {
        super(nombre);
        this.carnet = carnet;
        this.carrera = carrera;
    }

    @Override
    public void presentarse() {
        System.out.println("Soy " + nombre + ", carnet: " + carnet + ", carrera: " + carrera);
    }
}
}
