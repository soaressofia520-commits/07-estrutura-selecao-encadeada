import java.util.Scanner;

public class exercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salarioatual;
        double tempo;
        String cargo;
        double aumento;
        double novosalario;

        System.out.println("Salário atual: ");
        salarioatual = sc.nextDouble();

        System.out.println("Cargo: ");
        cargo = sc.next();

        System.out.println("Tempo de empresa: ");
        tempo = sc.nextDouble();

        if (cargo.equals("Gerente")) {
            if (tempo >= 5) {
                aumento = 0.10;
            } else if (tempo >= 3 && tempo < 5) {
                aumento = 0.09;
            } else {
                aumento = 0.08;
            }
        }
        else if (cargo.equals("Engenheiro")) {
            if (tempo >= 5) {
                aumento = 0.11;
            } else if (tempo >= 3 && tempo < 5) {
                aumento = 0.10;
            } else {
                aumento = 0.09;
            }
        }
        else if (cargo.equals("Tecnico")) {
            if (tempo >= 5) {
                aumento = 0.12;
            } else if (tempo >= 3 && tempo < 5) {
                aumento = 0.11;
            } else {
                aumento = 0.10;
            }
        }
        else {
            // Qualquer outro cargo fora da tabela
            aumento = 0.05;
        }
        aumento = salarioatual * aumento;
        novosalario = salarioatual + aumento;

        // Saída simples
        System.out.println("Salário Antigo: " + salarioatual);
        System.out.println("Novo Salário: " + novosalario);
        System.out.println("Diferença: " + aumento);



    }
}
