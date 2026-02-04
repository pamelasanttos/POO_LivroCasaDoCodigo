class Programa {
	public static void main(String[] args) {
		Conta minhaConta;
		minhaConta = new Conta();
		minhaConta.dono = "Nathan";
		minhaConta.saldo = 10000.0;
		System.out.println("Dono: " + minhaConta.dono + " | Saldo atual: " + minhaConta.saldo);
		}
}