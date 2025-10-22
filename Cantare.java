package ro.emanuel.cantari.pojo;

public class Cantare {

	private int id;
	private String compozitor;
	private String tara;
	private int ascultari;

	public Cantare() {
		super();
	}

	public Cantare(String compozitor, String tara, int ascultari) {
		super();
		this.compozitor = compozitor;
		this.tara = tara;
		this.ascultari = ascultari;
	}

	public Cantare(int id, String compozitor, String tara, int ascultari) {
		super();
		this.id = id;
		this.compozitor = compozitor;
		this.tara = tara;
		this.ascultari = ascultari;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCompozitor() {
		return compozitor;
	}

	public void setCompozitor(String compozitor) {
		this.compozitor = compozitor;
	}

	public String getTara() {
		return tara;
	}

	public void setTara(String tara) {
		this.tara = tara;
	}

	public int getAscultari() {
		return ascultari;
	}

	public void setAscultari(int ascultari) {
		this.ascultari = ascultari;
	}

	@Override
	public String toString() {
		return "Cantare [id=" + id + ", compozitor=" + compozitor + ", tara=" + tara + ", ascultari=" + ascultari + "]";
	}

}
