Aula de POO: 
class Conta { 
	int numero;
	String dono;
	double saldo;
	double limite;

	void deposita(double quantidade){
		this.saldo += quantidade;
}

	boolean saca(double quantidade){
		if (quantidade > this.saldo)
			return false; 
		
		else { 
			this.saldo -= quantidade;
			return true; 
		}
	}
	void transfere (Conta destino, double valor){
		this.saldo -= valor;
		destino.saldo += valor;
}
}
