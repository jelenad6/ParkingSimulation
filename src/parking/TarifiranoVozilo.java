package parking;

public class TarifiranoVozilo implements Tarifirano {
    private final int tarifnaZona;

    public TarifiranoVozilo(int tarifnaZona) {
        if (tarifnaZona < 0)
            throw new IllegalArgumentException("Tarifna zona ne može biti negativna.");
        this.tarifnaZona = tarifnaZona;
    }

    @Override
    public int getTarifnaZona() {
        return tarifnaZona;
    }
}
