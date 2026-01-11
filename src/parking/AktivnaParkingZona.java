package parking;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class AktivnaParkingZona {
    private final String naziv;
    private final List<ParkingAutomat> automati = new ArrayList<>();
    private final double tsr; // prosecno vreme između dolaska vozila u ms
    private final Random rand = new Random();
    private Tarifnik tarifnik;
    private final AtomicBoolean otvorena = new AtomicBoolean(false);
    private Thread simThread;

    public AktivnaParkingZona(String naziv, ParkingAutomat osnovniAutomat, int brojAutomata, double tsr) {
        if (brojAutomata <= 0)
            throw new IllegalArgumentException("Broj automata mora biti pozitivan.");
        this.naziv = naziv;
        this.tsr = tsr;
        for (int i = 0; i < brojAutomata; i++) {
            automati.add(osnovniAutomat.kopija());
        }
    }

    public void otvori(Tarifnik t) {
        if (otvorena.get()) return;
        this.tarifnik = t;
        automati.forEach(a -> a.setTarifnik(t));
        otvorena.set(true);
        simThread = new Thread(this::simulacijaDolazaka);
        simThread.start();
    }

    private void simulacijaDolazaka() {
        while (otvorena.get()) {
            try {
                // Interval (1 ± 0.3) * tsr
                double interval = tsr * (1 + (rand.nextDouble() - 0.5) * 0.6);
                Thread.sleep((long) interval);

                // Generisanje vozila
                int zona = rand.nextInt(tarifnik.brojZona());
                TarifiranoVozilo vozilo = new TarifiranoVozilo(zona);

                // Slucajan broj zapocetih sati (1-5)
                int sati = rand.nextInt(5) + 1;

                // Slucajan automat
                ParkingAutomat a = automati.get(rand.nextInt(automati.size()));
                a.naplati(vozilo, sati);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                System.err.println("Greška u simulaciji: " + e.getMessage());
            }
        }
    }

    public void zatvori() {
        otvorena.set(false);
        if (simThread != null) simThread.interrupt();
        try {
            if (simThread != null) simThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int ukupnoNaplaceno() {
        return automati.stream().mapToInt(ParkingAutomat::ukupnoNaplaceno).sum();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(naziv).append("(").append(ukupnoNaplaceno()).append("): ");
        for (int i = 0; i < automati.size(); i++) {
            sb.append(automati.get(i));
            if (i < automati.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }
}
