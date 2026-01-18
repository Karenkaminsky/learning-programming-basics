class Main {
    public static void main(String[] args) {
        Animal[] animal = new Animal[2];

        animal[0] = new Gato("Amora");
        animal[1] = new Passarinho("Fred");

        for (Animal a : animal) {
            //System.out.print(a.nome + " ");
            a.emitirSom();
        }
    }
}