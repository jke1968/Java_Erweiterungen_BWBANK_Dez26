package hkw.brennelemente;

import hkw.global.Brennbar;

public class Holz implements Brennbar {
	
	static {
		System.out.println("Klasse Holz geladen");
	}
	
	private int brennwert;
	private String typ;
	public Holz(String typ, int brennwert) {
		this.typ = typ;
		this.brennwert = brennwert;
	}
	public int brennen() {
		return brennwert;
	}
	@Override
	public String toString() {
		return "Holz [typ= "+typ+" ]";
	}
	String getTyp() {
		return typ;
	}

}
