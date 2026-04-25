package poliformismo1;

public class empleado {
	
	String nombre;

    public empleado(String nombre) {
        this.nombre = nombre;
    }

    public void resumen() {
        System.out.println("Empleado: " + nombre);
    }

    public static void main(String[] args) {
        empleado e = new Vendedor("Juan", 500);
        e.resumen();
    }
}

class Vendedor extends empleado {

    double comision;

    public Vendedor(String nombre, double comision) {
        super(nombre);
        this.comision = comision; // ✔ corregido
    }

    @Override
    public void resumen() {
        System.out.println("Vendedor: " + nombre + ", Comisión: " + comision);
    }
}
v  