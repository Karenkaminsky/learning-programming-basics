class Gato extends Animal{
	Gato(String nome){
		super(nome);
	}


	@Override
	void emitirSom(){
		System.out.println(nome + " faz: Miau");
	}
}