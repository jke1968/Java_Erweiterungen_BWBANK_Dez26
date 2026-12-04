package hkw;

public class Ofen {
	private Brennkammer bk;
	private int istTemperatur;
	private int sollTemperatur;
	
	public Ofen(int sollTemperatur) {
		bk = new Brennkammer(this);
		istTemperatur = 20;
		this.sollTemperatur = sollTemperatur;
	}
	public void beladen(Object material) {
		System.out.println("Ofen: lade Brennobjekt");
		bk.verbrennen((Holz)material);
		System.out.println("Ofen Ist-Temperatur: "+istTemperatur);
	}
	public int getIstTemperatur() {
		return istTemperatur;
	}
	public void erhoeheTemperatur(int brennwert) {
		istTemperatur = istTemperatur + brennwert;
	}
}
