package hkw;

public class Holz {
	
	static {
		System.out.println("Klasse Holz geladen");
	}
	
	private int brennwert;

    public String getTyp() {
        return typ;
    }

    private String typ;
	public Holz(String typ) {
		this.typ = typ;
	}
	public int brennen() {
		switch(typ) {
			case "Birke":
				return 30;
			case "Eiche":
				return 40;
			case "Kirsche":
				return 50;
			default:
				return 25;
		}
	}

}
