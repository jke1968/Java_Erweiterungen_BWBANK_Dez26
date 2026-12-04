package hkw.brennelemente;

public class Papier extends Holz {
	private int brennwert;
	private String typ;
	static {
		System.out.println("Klasse Papier geladen");
	}
	public Papier() {
		brennwert = 20;
		typ = "N.A.";
	}
	public Papier(String typ, int brennwert) {
		this.typ = typ;
		this.brennwert = brennwert;
	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("*** finalize : Papier verbrannt");
	}
	@Override
	public String toString() {
		return "Papier [brennwert=" + brennwert + ", typ=" + typ + "]";
	}

	
}
