import java.util.Scanner;

public class exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String login;
        String senha;

        System.out.println("Login: ");
        login = sc.next();

        if (login.equals("admin")){
            System.out.println("Senha: ");
            senha= sc.next();
            if (senha.equals("fiap2026")){
                System.out.println("Acesso liberado!");
            }
            else {
                System.out.println("Senha incorreta!");
            }

        }
        else {
            System.out.println("Usuario não encontrado!");
        }
    }
}
