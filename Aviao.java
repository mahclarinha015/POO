import java.util.Scanner;

public class Aviao {
    String tipo;
    String cor;
    double velocidade;
    int qtAssento;

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getVelocidade() {
        return velocidade;
    }
    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }
     public int getQtAssento() {
        return qtAssento;
    }
    public void setQtAssento(int qtAssento) {
        this.qtAssento = qtAssento;
    }




    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        Aviao aviao1 = new Aviao();
        Aviao aviao2 = new Aviao();
       Aviao aviao3 = new Aviao();


        
    //objeto 1//
        System.out.println("Digite o tipo: ");
        aviao1.setTipo(scanner.nextLine());

        System.out.println("Digite a cor: ");
        aviao1.setCor(scanner.nextLine());

        System.out.println("Digite a velocidade: ");
        aviao1.setVelocidade(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Digite a quantidade de assento: ");
        aviao1.setQtAssento(scanner.nextInt());
        scanner.nextLine();

        //objeto 2//
        System.out.println("Digite o tipo: ");
        aviao2.setTipo(scanner.nextLine());

        System.out.println("Digite a cor: ");
        aviao2.setCor(scanner.nextLine());

        System.out.println("Digite a velocidade: ");
        aviao2.setVelocidade(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Digite a quantidade de assento: ");
        aviao2.setQtAssento(scanner.nextInt());
        scanner.nextLine();

        //objeto 3//
        System.out.println("Digite o tipo: ");
        aviao3.setTipo(scanner.nextLine());

        System.out.println("Digite a cor: ");
        aviao3.setCor(scanner.nextLine());

        System.out.println("Digite a velocidade: ");
        aviao3.setVelocidade(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Digite a quantidade de assento: ");
        aviao3.setQtAssento(scanner.nextInt());
        scanner.nextLine();


        //objeto 1//
        System.out.println("-- Dados do convênio --");
        System.out.println("Tipo: " + aviao1.getTipo());
        System.out.println("Cor: " + aviao1.getCor());
        System.out.println("Velocidade: " + aviao1.getVelocidade());
        System.out.println("QtAssento: " + aviao1.getQtAssento());

        //objeto 2//
        System.out.println("-- Dados do convênio --");
        System.out.println("Tipo: " + aviao2.getTipo());
        System.out.println("Cor: " + aviao2.getCor());
        System.out.println("Velocidade: " + aviao2.getVelocidade());
        System.out.println("QtAssento: " + aviao2.getQtAssento());


        //objeto 3//
        System.out.println("-- Dados do convênio --");
        System.out.println("Tipo: " + aviao3.getTipo());
        System.out.println("Cor: " + aviao3.getCor());
        System.out.println("Velocidade: " + aviao3.getVelocidade());
        System.out.println("QtAssento: " + aviao3.getQtAssento());



      
    }
}