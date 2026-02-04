public class Main {
    public static void main(String[] args) {
        Conta minhaConta = new Conta("Maria Silva", 12345, "001", 1000.0, "01/01/2023");

        minhaConta.depositar(500.0);
        boolean saque = minhaConta.sacar(300.0);

        if (saque) {
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }

        minhaConta.exibeDados();
    }
}
