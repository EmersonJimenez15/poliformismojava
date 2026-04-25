package poliformismo1;

 class Animal {
	 public void hacerSonido() {
	        System.out.println("El animal hace un sonido");
	    }

	    public static void main(String[] args) {
	        Animal a = new Perro();
	        a.hacerSonido();
	    }
	}

	class Perro extends Animal {
	    @Override
	    public void hacerSonido() {
	        System.out.println("El perro ladra");
	    }
	}