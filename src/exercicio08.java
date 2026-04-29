import java.util.Scanner;

public class exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salaribruto;
        double aliquota;
        double imposto;
        double salarioliquido;

        System.out.println("Salário Bruto: " );
        salaribruto = sc.nextDouble();

        if (salaribruto <= 2112){
            aliquota = 7.5;
        }
        else if (salaribruto <= 3751.05) {
            aliquota = 15;
        }
        else if (salaribruto <= 4664.68) {
            aliquota = 22.5;
        }
        else {
            aliquota = 27.5;
        }

        imposto = salaribruto * aliquota / 100;
        salarioliquido = salaribruto - imposto;

        System.out.println("Seu salário é: " + salarioliquido);
        System.out.println("Seu salário é: " + salaribruto);
        System.out.println("Alíquota: " + aliquota + "%");
        System.out.println("Imposto: " +  imposto);

    }
}
