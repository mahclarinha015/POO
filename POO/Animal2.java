import java.util.Scanner;

class Animal2 {
    String nome;
    int idade;
    double peso;
    String especie;


    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }


    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }


    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }


    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        Animal2 animal = new Animal2();


        System.out.println("Digite o nome:");
        animal.setNome(scanner.nextLine());

        System.out.println("Digite a idade:");
        animal.setIdade(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Digite a especie:");
        animal.setEspecie(scanner.nextLine());

        System.out.println("Digite o peso:");
        animal.setPeso(scanner.nextDouble());


        System.out.println("-- Dados da Pessoa --");
        System.out.println("Nome: " + animal.getNome());
        System.out.println("Idade: " + animal.getIdade());
        System.out.println("Especie: " +animal.getEspecie());
        System.out.println("Peso: " + animal.getPeso());

        scanner.close();
    }
}