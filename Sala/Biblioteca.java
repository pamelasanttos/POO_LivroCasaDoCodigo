class Biblioteca {
    Livro[] livros = new Livro[5]; 
    int contador;

    void adicionarLivro(Livro livro) {
        this.livros[this.contador] = livro;
	this.contador++;
	}

    
    void mostrarLivros() {
	for (int i = 0; i < this.contador; i++) { 
            this.livros[i].exibirDetalhes();
        }
    

    
    
