package hkw;

import hkw.brennelemente.Dose;
import hkw.brennelemente.Holz;
import hkw.brennelemente.Papier;
import hkw.moebel.Metallschrank;
import hkw.moebel.Sofa;
import hkw.ofen.Ofen;

public class JMain_02_A {
	public static void main(String[] args) {
		OfenController controller = new OfenController();
		controller.verbrenne();
	}
}
