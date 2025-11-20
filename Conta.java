public class Conta {
    private final int numConta;
    private String nome;
    private double saldo;
    public static final int TAXA = 5;
    
    // Construtor completo
    public Conta(int numConta, String nome, double saldoInicial) {
        this.numConta = numConta;
        this.nome = nome;
        this.saldo = saldoInicial;
    }

    // Construtor sem depósito inicial
    public Conta(String nome, int numConta) {
        this.numConta = numConta;
        this.nome = nome;
    }

    public int getNumConta() {
        return numConta;
    }

    public String getNome() {
        return nome;
    }


    public double getSaldo() {
        return saldo;
    }

    public void addDeposito(double valor) {
        this.saldo += valor;
    }

    public void fazerSaque(double saque) {
        saldo = saldo - saque - TAXA;
    }

    public String toString() {
        return "CONTA " + numConta + " , NOME: " + nome + ", SALDO: " + saldo;
    }
}