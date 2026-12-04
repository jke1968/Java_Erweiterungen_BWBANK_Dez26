package hkw;

public class JMain_00 {

	public static void main(String[] args) {
		// erzeuge Ofen mit Solltemperatur = 100
		Ofen ofen = new Ofen(100);
		ofen.beladen(new Holz());
		ofen.beladen(new Holz());
		ofen.beladen(new Holz());
		
	}
}
