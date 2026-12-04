package hkw.brennelemente;

public class Papier extends Holz {

//	static {
//		System.out.println("Papier erzeugt");
//	}
	
	public Papier(String typ) {
		super(typ);
	}
	@Override
	public String toString() {
		return "Papier [toString()=" + super.toString() + "]";
	}
}
