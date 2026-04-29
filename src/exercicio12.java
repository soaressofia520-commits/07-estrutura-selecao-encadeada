import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double peso;
        double altura;
        double imc;

        System.out.println("Informe sua peso: ");
        peso = sc.nextDouble();

        System.out.println("Informe sua altura: ");
        altura = sc.nextDouble();

        imc = peso / (altura * altura);
        System.out.println(" Seu imc é: " + imc);

        if (imc <= 18.5){
            System.out.println("Abaixo do peso ");
        }
        else if ( imc <= 24.9) {
            System.out.println("Peso normal");
        }
        else if (imc <= 29.9) {
            System.out.println("Sobrepeso");
        }
        else if ( imc <= 39.9) {
            System.out.println("Obesidade");
        }
        else {
            System.out.println("Obesidade grave");
        }

    }

    }


