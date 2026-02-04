import java.util.Scanner;

class Programa{

	public static void main(String[] args){

		Scanner scan = new Scanner(System.in);
	
		Conta minhaConta;
		minhaConta = new Conta();
		minhaConta.dono = "Duke";
		minhaConta.saldo = 1000.0;
		Conta minhaConta2= new Conta();
		minhaConta2.dono= "José";
		minhaConta2.saldo=3000.00;

		minhaConta.transfere(minhaConta2, 200);

		if(minhaConta.sacar(1001)){
			System.out.println("Saldo insuficiente");
		}else{
			System.out.println("Saque realizado com sucesso");
		}

		minhaConta.depositar(1000);
		System.out.println("Saldo atual: R$" + minhaConta.saldo);

		minhaConta.deposita(500); 
	
	}
}