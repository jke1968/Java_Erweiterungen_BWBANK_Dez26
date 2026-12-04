package hkw;

import java.util.Scanner;

import hkw.brennelemente.Dose;
import hkw.brennelemente.Holz;
import hkw.brennelemente.Papier;
import hkw.ofen.Ofen;
import hkw.util.ObjectFactory;

public class OfenController {

    private Ofen ofen;
    private ObjectFactory objectFactory;

    public OfenController() {
        ofen = new Ofen();
        objectFactory = new ObjectFactory();
    }

    public void verbrennen() {
        System.out.println("-> Starte HKW Simulation <-");
        for (int i = 0; i < 2; i++) {
            ofen.beladen(new Dose("Blech", 5));
            ofen.beladen(new Holz("Birke", 20));
            ofen.beladen(new Holz("Kirsche", 45));
            ofen.beladen(new Holz("Eiche", 35));
            ofen.beladen(new Papier("Pappe", 5));
            System.gc();
        }
        System.out.println("-> Beende HKW Simulation <-");
    }

    public void verbrenneInteraktiv() {
        Scanner scanner = new Scanner(System.in);
        String classname = "";
        String type = "";
        int brennwert = 0;
        System.out.println("-> Starte HKW Simulation <-");
        while (true) {
            System.out.println("Enter classname (EXIT to terminate program) ");
            classname = scanner.nextLine();
            if (classname.equals("EXIT")) {
                break;
            }
            System.out.println("Enter type: ");
            type = scanner.nextLine();
            System.out.println("Enter brennwert: ");
            brennwert = 0;
            try {
                brennwert = Integer.parseInt(scanner.nextLine());
                Object material = objectFactory.create(classname, type, brennwert);
                // Die ObjectFactory gibt null zurueck,
                // wenn kein Objekt erzeugt werden konnte
                if (material != null) {
                    ofen.beladen(material);
                } else {
                    System.out.println("Kein Brennvorgang gestartet");
                }
            } catch (NumberFormatException ex) {
                System.out.println(ex.getMessage());
            }
        }
        scanner.close();
        System.out.println("-> Beende HKW Simulation <-");
    }

}


