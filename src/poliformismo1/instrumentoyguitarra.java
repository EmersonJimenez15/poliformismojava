package poliformismo1;

public class instrumentoyguitarra {

	public void tocar() {
        System.out.println("Se toca un instrumento");
    }

    public static void main(String[] args) {
        instrumentoyguitarra i = new guitarra();
        i.tocar();
    }
}

class guitarra extends instrumentoyguitarra {

    @Override
    public void tocar() {
        System.out.println("La guitarra suena");
    }
}
