class Passarinho extends Animal{
	Passarinho(String nome){
		super(nome);
	}

	@Override

	void emitirSom(){
		System.out.println(nome + " o passarinho faz: fiu fiu");
	}
}