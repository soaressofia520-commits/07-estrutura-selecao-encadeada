import java.util.Scanner;

public class exericicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor1;
        int valor2;
        int valor3;


        System.out.println("Digite 3 valores: ");
        valor1 = sc.nextInt();
        valor2 = sc.nextInt();
        valor3 = sc.nextInt();

        if (valor1 != valor2 && valor1 != valor3 &&  valor2 != valor3 ){
            if (valor1 < valor2 && valor1 < valor3) {
                System.out.println(" O menor valor é: " + valor1);
            }
            else if ( valor2 < valor3) {
                System.out.println( "O menor valor é: " + valor2);
            }
            else {
                System.out.println("O menor valor é: " + valor3);
            }
        }
        else {
            System.out.println("Os valores devem ser diferentes! ");
        }

    }

}
