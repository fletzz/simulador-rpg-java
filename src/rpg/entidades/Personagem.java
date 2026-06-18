package rpg.entidades;

public class Personagem {
	private String nome;
	private int vida;
	private int vidaMaxima;
	private String raca;
	private String classe;
	private int level;
	private int stamina;
	private int poderDeAtaque;
	
	public Personagem(String nome, String raca, String classe) {
		this.nome = nome;
		this.raca = raca;
		this.classe = classe;
		this.vida = 10;
		this.vidaMaxima = 10;
		this.level = 1;
		this.stamina = 10;
		this.poderDeAtaque = 5;
	}
	
	

}
