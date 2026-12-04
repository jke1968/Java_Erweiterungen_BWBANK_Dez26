package hkw.ofen;

import hkw.global.Brennbar;

public class Ofen {
	private class Brennkammer {
		public void verbrennen(Brennbar material) throws TemperaturException {
			int brennwert = material.brennen();
			System.out.println("Brennkammer: verbrenne "+ material +" mit Brennwert "+brennwert);
			Ofen.this.erhoeheTemperatur(brennwert);
			if(Ofen.this.getIstTemperatur()>Ofen.this.getSollTemperatur()) {
				throw new TemperaturException(Ofen.this.getIstTemperatur(),"Ofentemperatur zu hoch ");
			}		
		}
	}
	private Brennkammer bk;
	private int istTemperatur;
	private int sollTemperatur;
	private int kuehlTemperatur;
	public Ofen() {
		bk = new Brennkammer();
		istTemperatur = 20;
		sollTemperatur = 100;
		kuehlTemperatur = 30;
	}
	public boolean beladen(Object material) {
		System.out.println("Ofen: lade Brennobjekt");
		try {
			bk.verbrennen((Brennbar) material);
		} catch (ClassCastException e) {
			System.out.println("Hinweis: das Material "+material+" kannn nicht verbrannt werden");
		    return false;
		} catch (TemperaturException e) {
			System.out.println(e.getMessage());
			System.out.println("Ofen: aktiviere Kuehlung");
			istTemperatur = istTemperatur - kuehlTemperatur;
			System.out.println("Ofen Temperatur: "+istTemperatur);
		}
		return true;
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
