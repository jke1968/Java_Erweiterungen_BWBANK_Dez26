package hkw.moebel;

import hkw.global.Brennbar;

public class Sofa extends Moebel implements Brennbar{

	private int brennwert;
	
	public Sofa(String typ, int brennwert) {
		super(typ);
		this.brennwert = brennwert;
	}

	@Override
	public String toString() {
		return "Sofa [typ= "+getTyp()+" ]";
	}

	@Override
	public int brennen() {
		return brennwert;
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize : Sofa verbrannt");
	}

	@Override
	public int compareTo(Brennbar o) {
		return brennen() - o.brennen();
	}

	
	
}
