package ro.emanuel.scoala.pojo;

public class Elev {
	private int id;
	private String elev;
	private String hobby;
	private int nota;

	public Elev() {
	}

	public Elev(int id, String elev, String hobby, int nota) {
		this.id = id;
		this.elev = elev;
		this.hobby = hobby;
		this.nota = nota;
	}

	public Elev(String elev, String hobby, int nota) {
		this.elev = elev;
		this.hobby = hobby;
		this.nota = nota;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getElev() {
		return elev;
	}

	public void setElev(String elev) {
		this.elev = elev;
	}

	public String getHobby() {
		return hobby;
	}

	public void setHobby(String hobby) {
		this.hobby = hobby;
	}

	public int getNota() {
		return nota;
	}

	public void setNota(int nota) {
		this.nota = nota;
	}

	@Override
	public String toString() {
		return "Elev [id=" + id + ", elev=" + elev + ", hobby=" + hobby + ", nota=" + nota + "]";
	}
	
	
}