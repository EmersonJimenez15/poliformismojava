package poliformismo1;

public class productoyproductodigital {

	String nombre;
    double precio;

    public productoyproductodigital(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarDescripcion() {
        System.out.println(nombre + " - Q" + precio);
    }

    public static void main(String[] args) {
        productoyproductodigital p = new productodigital("Curso Java", 100, "Descarga inmediata");
        p.mostrarDescripcion();
    }
}

class productodigital extends productoyproductodigital {

    String extra;

    public productodigital(String nombre, double precio, String extra) {
        super(nombre, precio);
        this.extra = extra;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println(nombre + " - Q" + precio + " (" + extra + ")");
    }
}
