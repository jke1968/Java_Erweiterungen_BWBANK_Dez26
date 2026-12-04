package hkw;

public class Ofen {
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
            bk.verbrennen((Holz) material);
        } catch (ClassCastException e) {
            System.out.println("Hinweis: das Material " + material + " kannn nicht verbrannt werden");
        } catch (TemperaturException e) {
            System.out.println(e.getMessage());
            System.out.println("Ofen: aktiviere Kühlung");
            istTemperatur = istTemperatur - kuehlTemperatur;
            System.out.println("Ofen Temperatur: " + istTemperatur);
        }
    }

    public int getIstTemperatur() {
        return istTemperatur;
    }

    public void erhoeheTemperatur(int brennwert) throws TemperaturException {
        istTemperatur = istTemperatur + brennwert;
        System.out.println("Ofen: Temperatur erhöht -> istTemperatur= " + istTemperatur);
        if (istTemperatur > sollTemperatur) {
            throw new TemperaturException(istTemperatur, "Ofentemperatur zu hoch ");
        }
    }

    public int getSollTemperatur() {
        // TODO Auto-generated method stub
        return sollTemperatur;
    }
}
