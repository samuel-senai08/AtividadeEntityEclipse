package ExercicioFixação;

public class Professor {

	private String nome;
	private String email;
	private String especialidade;
	
	public Professor (String nome, String email, String especialidade) {
		this.email = email;
		this.especialidade = especialidade;
		this.nome = nome;
		
		
	}

	public String getNome() {
		return nome;
	}


	public String getEmail() {
		return email;
	}

	public String getEspecialidade() {
		return especialidade;
	}

}
