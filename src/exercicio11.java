import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double peso;
        double frete;

        System.out.println("Peso: ");
        peso = sc.nextDouble();


        if (peso <= 1){
            frete = 10;
        }
        else if (peso <= 5) {
            frete= 18;
        }
        else if (peso <= 20) {
            frete = 35;
        }
        else {
            frete = 60;
        }
        System.out.println("Valor do frete: " + frete);
    }
}
