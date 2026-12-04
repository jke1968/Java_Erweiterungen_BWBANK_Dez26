package hkw.moebel;

public class Moebel {
	private String typ;

	public Moebel(String typ) {
		super();
		this.typ = typ;
	}

	public String getTyp() {
		return typ;
	}

	@Override
	public String toString() {
		return "Moebel [typ=" + typ + "]";
	}
	
	
}
