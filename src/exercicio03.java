import java.util.Scanner;

public class exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         int valora;
         int valorb;
         int valorc;
         int valordelta;
         double x1;
         double x2;


        System.out.println("Digite o valor de a ");
        valora = sc.nextInt();

        if ( valora == 0  ){
            System.out.println(" Não é possivel descobrir o valor de delta!");
        }
        else {
            System.out.println("Digite o valor de b ");
            valorb = sc.nextInt();
            System.out.println("Digite o valor de c ");
            valorc = sc.nextInt();
            valordelta = valorb * valorb - 4 * valora * valorc;
            if (valordelta < 0) {
                System.out.println("Nao é possivel descobrir valor de x! ");
            }
            else {
                x1 = (-valorb + Math.sqrt(valordelta)) / (2 * valora);
                x2 = (-valorb + Math.sqrt(valordelta)) / (2 * valora);
                System.out.printf("x1 = %.2f", x1);

                System.out.printf("x2 = %.2f", x2);
            }
        }
    }
}
