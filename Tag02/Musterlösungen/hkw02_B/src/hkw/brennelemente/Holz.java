package hkw.brennelemente;

import hkw.global.Brennbar;

public class Holz implements Brennbar {
	
	static {
		System.out.println("Klasse Holz geladen");
	}
	
	private int brennwert;
	private String typ;
	public Holz() {
		brennwert = 25;
		typ = "N.A.";
	}
	public Holz(String typ, int brennwert) {
		this.typ = typ;
		this.brennwert = brennwert;
	}
	public int brennen() {
		return brennwert;
	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("*** finalize : Holz verbrannt");
	}
	@Override
	public String toString() {
		return "Holz [brennwert=" + brennwert + ", typ=" + typ + "]";
	}
	@Override
	public int compareTo(Brennbar o) {
		return brennen() - o.brennen();
	}
}
