package hkw.moebel;

import hkw.global.Brennbar;

public class Sofa extends Moebel implements Brennbar{
	private String typ;
	public Sofa() {
		this("N.A.");
	}
	public Sofa(String typ) {
		this.typ = typ;
	}
	@Override
	public int brennen() {
		return 50;
	}
	@Override
	public String toString() {
		return "Sofa [typ=" + typ + "]";
	}
	
}
