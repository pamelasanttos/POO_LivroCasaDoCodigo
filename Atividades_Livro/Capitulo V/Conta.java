public class Conta {
    // atributos privados (encapsulamento)
    private String titular;
    private double saldo;
    private static int contador = 0; // para identificador único
    private final int identificador;

    // construtor padrão
    public Conta() {
        contador++;
        this.identificador = contador;
    }

    // construtor opcional com titular
    public Conta(String titular) {
        this(); // chama o construtor padrão
        this.titular = titular;
    }

    // getters
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getIdentificador() {
        return identificador;
    }

    // setters (somente onde faz sentido)
    public void setTitular(String titular) {
        this.titular = titular;
    }

    // métodos da conta
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) saldo -= valor;
    }

    // calcula rendimento (pode ser considerado um getter)
    public double calculaRendimento() {
        return saldo * 0.1; // exemplo: rendimento 10%
    }

    // método opcional para validar datas
    public static boolean dataValida(int dia, int mes, int ano) {
        if (mes < 1 || mes > 12) return false;
        int[] diasNoMes = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        // ano bissexto
        if (ano % 4 == 0 && (ano % 100 != 0 || ano % 400 == 0)) diasNoMes[2] = 29;
        return dia >= 1 && dia <= diasNoMes[mes];
    }
}

