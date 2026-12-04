package hkw.brennelemente;

public class Papier extends Holz {

	static {
		System.out.println("Klasse Papier geladen");
	}
	
	public Papier(String typ, int brennwert) {
		super(typ,brennwert);
	}
	@Override
	public String toString() {
		return "Papier [typ= "+getTyp()+"]";
	}

}
