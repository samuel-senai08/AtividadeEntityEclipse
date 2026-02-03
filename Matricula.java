package ExercicioFixação;

public class Matricula {

	private String matricula;
	private int datamatricula;
	private String status;
	
	public Matricula (String matricula, int datamatricula, String status) {
		this.datamatricula = datamatricula;
		this.status = status;
		
		
	}

	public int getDatamatricula() {
		return datamatricula;
	}

	public String getStatus() {
		return status;
	}
}
