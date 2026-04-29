import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int categoria;
        String veiculo;
        double valordopedagio = 0;

        System.out.println("Categoria do veiculo: ");
        categoria = sc.nextInt();

        System.out.println("Veiculo: ");
        veiculo = sc.next();

        if (categoria == 1) {
            if (veiculo.equals("Moto")) {
                valordopedagio = 4.50;
            }
        } else if (categoria == 2) {
            if (veiculo.equals("Carro")) {
                valordopedagio = 9;
            }

        } else if (categoria == 3) {
            if (veiculo.equals("Carro com reboque")) {
                valordopedagio = 13.50;
            }
        } else if (categoria == 4) {
            if (veiculo.equals("Caminhão 2 eixos")) {
                valordopedagio = 18;
            }
        }
        else {
            System.out.println("Categoria Invalida");
        }
        System.out.println("valor do pedagio é " + valordopedagio );




    }
}

