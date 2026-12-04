package hkw.brennelemente;

import hkw.global.Brennbar;

public class Holz implements Brennbar{
	
//	static {
//		System.out.println("Holz erzeugt");
//	}
	
	private int brennwert;
	private String typ;
	
	public Holz(String typ) {
		this.typ = typ;
		brennwert = 30;
	}
	
	public int brennen() {
		return brennwert;
	}

	@Override
	public String toString() {
		return "Holz [brennwert=" + brennwert + ", typ=" + typ + "]";
	}

	
}
