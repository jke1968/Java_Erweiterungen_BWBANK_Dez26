package hkw;

public class Papier extends Holz {

	static {
		System.out.println("Klasse Papier geladen");
	}
	
	public Papier(String typ) {
		super(typ);
	}

	@Override
	public int brennen() {
		switch(getTyp()) {
			case "Pappe":
				return 10;
			default:
				return 5;
		}
	}
}
