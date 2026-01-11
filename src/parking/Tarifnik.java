package parking;

public class Tarifnik {
    private final int[] cene;

    public Tarifnik(int[] cene) {
        if (cene == null || cene.length == 0)
            throw new IllegalArgumentException("Tarifnik mora imati bar jednu zonu.");
        this.cene = cene.clone();
    }

    public int brojZona() {
        return cene.length;
    }

    public int cenaZaZonu(int zona) {
        if (zona < 0 || zona >= cene.length)
            throw new IllegalArgumentException("Nepostojeća tarifna zona: " + zona);
        return cene[zona];
    }
}
