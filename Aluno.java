package ExercicioFixação;

public class Aluno {
	private String nome;
	private int datanascimento;
	private String email;
	
	public Aluno (String nome, int datanascimento,String email ) {
		this.nome = nome;
		this.datanascimento = datanascimento;
		this.email = email;
	}

	public String getNome() {
		return nome;
	}

	public int getDatanascimento() {
		return datanascimento;
	}

	public String getEmail() {
		return email;

		
	}

}
