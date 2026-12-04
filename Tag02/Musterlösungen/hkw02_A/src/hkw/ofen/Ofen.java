package hkw.ofen;

import hkw.brennelemente.Holz;
import hkw.global.Brennbar;

public class Ofen {
	
	private class Brennkammer {
		private Ofen ofen;
		public void verbrennen(Brennbar material) throws TemperaturException {
			int brennwert = material.brennen();
			System.out.println("Brennkammer: verbrenne "+material+ " mit Brennwert "+brennwert);
			ofen.erhoeheTemperatur(brennwert);
			if(ofen.getIstTemperatur()>ofen.getSollTemperatur()) {
				throw new TemperaturException(ofen.getIstTemperatur(),"Ofentemperatur zu hoch ");
			}		
		}
		public Brennkammer(Ofen ofen) {
			this.ofen = ofen;
		}
	}

	
	private Brennkammer bk;
	private int istTemperatur;
	private int sollTemperatur;
	private int kuehlTemperatur;
	public Ofen() {
		bk = new Brennkammer(this);
		istTemperatur = 20;
		sollTemperatur = 100;
		kuehlTemperatur = 30;
	}
	public void beladen(Object material) {
		System.out.println("Ofen: lade Brennobjekt");
		try {
			bk.verbrennen((Brennbar) material);
		} catch (ClassCastException e) {
			System.out.println("Hinweis: das Material "+material+" kannn nicht verbrannt werden");
		} catch (TemperaturException e) {
			System.out.println(e.getMessage());
			System.out.println("Ofen: aktiviere Kuehlung");
			istTemperatur = istTemperatur - kuehlTemperatur;
			System.out.println("Ofen Temperatur: "+istTemperatur);
		}
	}
	public int getIstTemperatur() {
		return istTemperatur;
	}

	public void erhoeheTemperatur(int brennwert) {
		istTemperatur = istTemperatur + brennwert;
		System.out.println("Ofen: Temperatur erhoeht -> istTemperatur= "+istTemperatur);
	}
	public int getSollTemperatur() {
		// TODO Auto-generated method stub
		return sollTemperatur;
	}
}
