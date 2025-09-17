package Metodo_construtor;

public class ConstrutorPessoa {
	public static void main(String[] args) {

		Pessoa jogador1 = new Pessoa();
		Pessoa jogador2 = new Pessoa("Vitor Roque", 20);
		Pessoa jogador3 = new Pessoa("Neymar");
		Pessoa jogador4 = new Pessoa(36);

		System.out.println("Nome: " + jogador1.getNome() +"/ Idade: " +  jogador1.getIdade());
		System.out.println("------------");
		System.out.println(jogador2.getNome()+ "/ idade: " + jogador2.getIdade());
		System.out.println("------------");
		System.out.println(jogador3.getNome() + "/ idade: " + jogador3.getIdade());
		System.out.println("------------");
		System.out.println("Nome: " + jogador4.getNome() + "/  Idade: "  + jogador4.getIdade());

	}

}
