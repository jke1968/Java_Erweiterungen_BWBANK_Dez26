package hkw;

import hkw.brennelemente.Dose;
import hkw.brennelemente.Holz;
import hkw.brennelemente.Papier;
import hkw.moebel.Metallschrank;
import hkw.moebel.Sofa;
import hkw.ofen.Ofen;

/**
 * Der Ofencontroller bietet unterschiedliche Methoden
 * zur Steuerung des Verbrennvorgangs
 */
public class OfenController {
    private Ofen ofen;
    public OfenController() {
        ofen = new Ofen();
    }
    public void verbrenne() {
        System.out.println("-> Starte HKW Simulation <-");
        for(int i=0; i<2;i++) {
            ofen.beladen(new Dose("Blech"));
            ofen.beladen(new Holz("Birke",20));
            ofen.beladen(new Holz("Kirsche",45));
            ofen.beladen(new Sofa("Kord",35));
            ofen.beladen(new Papier("Pappe",5));
            ofen.beladen(new Metallschrank("Alu"));
        }
        System.out.println("-> Beende HKW Simulation <-");
    }
}
