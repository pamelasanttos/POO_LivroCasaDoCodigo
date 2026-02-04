class FibonacciDuasVariaveis {
    public static void main(String[] args) {
        int a = 0; 
        int b = 1; 

        System.out.print(a + " " + b); 

        for (int i = 2; i < 10; i++) { 
            int proximo = a + b;  
            System.out.print(" " + proximo);

           
            a = b;
            b = proximo;
        }

        System.out.println(); 
    }
}
