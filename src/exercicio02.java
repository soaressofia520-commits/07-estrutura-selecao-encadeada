import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int diaria;
        double conta;
        double taxa;



        // entradas de dados

        System.out.println("Informe o total de diaria: ");
        diaria = sc.nextInt();

        //processamento de dados

        if(diaria > 15) {
            taxa = 15.50;
        }
        else if (diaria == 15){
            taxa = 36;
        }
        else {
            taxa = 58;
        }
        conta = (diaria * 250) + (taxa*diaria);

        // saida de dados
        System.out.println("O valor da conta é: " + conta);


    }

}
