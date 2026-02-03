package ExercicioFixação;

public class Curso {
	private String nome;
	private double cargahorario;
	private String descricao;
	
	public Curso (String nome, double cargahoraria, String descricao) {
		this.nome = nome;
		this.cargahorario = cargahoraria;
		this.descricao = descricao;
		
	}

	public String getNome() {
		return nome;
	}

	public double getCargahorario() {
		return cargahorario;
	}

	public String getDescricao() {
		return descricao;
	}


}
