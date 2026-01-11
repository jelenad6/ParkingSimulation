package parking;

import java.util.concurrent.atomic.AtomicInteger;

public class ParkingAutomat {
    private static final AtomicInteger GEN = new AtomicInteger(0);

    private final int id;
    private Tarifnik tarifnik;
    private int naplaceno;

    public ParkingAutomat() {
        this.id = GEN.incrementAndGet();
        this.naplaceno = 0;
    }

    // Kopija automata
    public ParkingAutomat kopija() {
        ParkingAutomat kopija = new ParkingAutomat();
        kopija.tarifnik = this.tarifnik;
        return kopija;
    }

    public synchronized void setTarifnik(Tarifnik t) {
        this.tarifnik = t;
        this.naplaceno = 0;
    }

    public synchronized void naplati(Tarifirano vozilo, int sati) {
        if (tarifnik == null)
            throw new IllegalStateException("Tarifnik nije postavljen.");
        if (sati <= 0)
            throw new IllegalArgumentException("Broj sati mora biti pozitivan.");

        int zona = vozilo.getTarifnaZona();
        int cena = tarifnik.cenaZaZonu(zona);
        naplaceno += cena * sati;
    }

    public synchronized int ukupnoNaplaceno() {
        return naplaceno;
    }

    @Override
    public synchronized String toString() {
        return id + "(" + naplaceno + ")";
    }
}
