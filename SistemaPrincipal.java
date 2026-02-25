package br.com.fiapride.main;

// Importamos a classe Passageiro para que o sistema a reconheça
import br.com.fiapride.model.Carro;

public class SistemaPrincipal {

	public static void main(String[] args) {
		// INSTANCIAÇÃO
		// O comando 'new' aloca memória para um novo objeto.
		// Criando o primeiro passageiro (Objeto 1)
		Carro carro1 = new Carro();
		carro1.modelo = "Suv";
		carro1.combustivel = "Diesel";
		carro1.ano = 2008;
		carro1.marca = "Toyota";
		carro1.quantidaderodas = 4;
		carro1.quantidaderodascontroladas = 4;

		// Criando o segundo passageiro (Objeto 2)
		Carro carro2 = new Carro();
		carro2.modelo = "Sedan";
		carro2.combustivel = "Gasolina";
		carro2.ano = 2025;
		carro2.marca = "Honda";
		carro2.quantidaderodas = 4;
		carro2.quantidaderodascontroladas = 2;

		// Exibindo os dados no Console
		System.out.println("--- Sistema FiapRide ---");
		System.out.println("| CARRO-1 |");
		System.out.println("modelo: " + carro1.modelo + " | combustivel: " + carro1.combustivel);
		System.out.println("ano: " + carro1.ano + " | marca: " + carro1.marca);
		System.out.println("quantidaderodas: " + carro1.quantidaderodas + " | quantidaderodascontroladas: " + carro1.quantidaderodascontroladas);
		System.out.println("| CARRO-2 |");
		System.out.println("modelo: " + carro2.modelo + " | combustivel: " + carro2.combustivel);
		System.out.println("ano: " + carro2.ano + " | marca: " + carro2.marca);
		System.out.println("quantidaderodas: " + carro2.quantidaderodas + " | quantidaderodascontroladas: " + carro2.quantidaderodascontroladas);
		

		// Teste mental: Se eu mudar o nome do passageiro1, o passageiro2 muda?
	}
}