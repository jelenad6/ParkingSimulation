

package parking;


public class Main {

    public static void main(String[] args) throws InterruptedException {
        // Osnovni automat
        ParkingAutomat osnovniAutomat = new ParkingAutomat();

        // Parking zona sa 3 automata, tsr=1000ms
        AktivnaParkingZona zona = new AktivnaParkingZona("ZonaA", osnovniAutomat, 3, 1000);

        // Tarifnik: 3 zone, cene 50, 70, 100
        int[] cene = {50, 70, 100};
        Tarifnik tarifnik = new Tarifnik(cene);

        System.out.println("Otvaranje zone...");
        zona.otvori(tarifnik);

        Thread.sleep(5000); // simulacija rada 5s
        System.out.println("Stanje posle 5s: " + zona);

        Thread.sleep(5000); // simulacija rada 5s
        System.out.println("Zatvaranje zone...");
        zona.zatvori();

        System.out.println("Stanje nakon zatvaranja: " + zona);

        System.out.println("Uništavanje zone...");
        
    }
}
