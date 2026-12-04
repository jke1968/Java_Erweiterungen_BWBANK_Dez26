package hkw;

public class JMain_02 {
	public static void main(String[] args) {
		System.out.println("STARTE SIMULATION");
		Ofen ofen = new Ofen();
		ofen.beladen(new Holz("Kirsche"));
		ofen.beladen(new Holz("Eiche"));
		ofen.beladen(new Dose("Alu"));
		ofen.beladen(new Papier("Pappe"));
		System.out.println("ENDE SIMULATION");
	}
}
 