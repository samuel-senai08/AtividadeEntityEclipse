package ExercicioFixação;

public class Disciplina {
	private String nome;
	private double cargahoraria;
	private String descricao;
	
	public Disciplina (String nome, double cargahoraria, String descricao) {
		this.nome = nome;
		this.cargahoraria = cargahoraria;
		this.descricao = descricao;
		
	}

	public String getNome() {
		return nome;
	}


	public double getCargahoraria() {
		return cargahoraria;
	}


	public String getDescricao() {
		return descricao;
	}

}
