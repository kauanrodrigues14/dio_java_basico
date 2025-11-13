import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[]args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu nome completo: ");
        String nomeCliente = leitor.nextLine();
        System.out.println("Por favor digite o número da sua conta: ");
        int conta = leitor.nextInt();
        System.out.println("Por favor digite o número de sua Agência: ");
        String agencia = leitor.next();
        System.out.println("Digite seu saldo: ");
        double saldo =+leitor.nextDouble();

        System.out.print("Olá "+ nomeCliente +" obrigado por criar uma conta em nosso banco, sua Agência é: "+ agencia +
                " ,Conta: "+conta+ " e seu saldo de: "+ saldo +" Já está disponivel para saque!!" );
    }
}