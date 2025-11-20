import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número da conta: ");
        int numConta = sc.nextInt();
        while (numConta <= 0) {
            System.out.println("CONTA NÃO IDENTIFICADA! TENTE NOVAMENTE:");
            numConta = sc.nextInt();
        }
        sc.nextLine();

        System.out.println("Digite o nome: ");
        String nome = sc.nextLine().toUpperCase();

        System.out.println("Deseja fazer um depósito inicial? (s/n): ");
        char resp = sc.next().charAt(0);

        Conta conta;

        if (resp == 's') {
            System.out.println("Digite o depósito inicial: ");
            double depInicial = sc.nextDouble();
            while (depInicial <= 0) {
                System.out.println("DEPÓSITO INVÁLIDO! TENTE NOVAMENTE:");
                depInicial = sc.nextDouble();
            }
            conta = new Conta(numConta, nome, depInicial);
        } else {
            conta = new Conta(nome, numConta);
        }
        System.out.println(conta);
        System.out.println();

        System.out.println("Digite o valor do depósito: ");
        double deposito = sc.nextDouble();
        while (deposito <= 0) {
            System.out.println("DEPÓSITO INVÁLIDO! TENTE NOVAMENTE:");
            deposito = sc.nextDouble();
        }
        conta.addDeposito(deposito);

        System.out.println(conta);
        System.out.println();

        System.out.println("Digite o valor do saque: ");
        double saque = sc.nextDouble();
        while (saque <= 0) {
            System.out.println("SAQUE INVÁLIDO! TENTE NOVAMENTE:");
            saque = sc.nextDouble();
        }

        conta.fazerSaque(saque);

        System.out.println("FINAL = " + conta);
    }
}
