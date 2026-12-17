package techstore;

public class OrdinateurPortable extends Ordinateur {
    private long capaciteBatterie;

    public OrdinateurPortable(int id, String nom, String reference, double prix,
            double resolutionEcran, String processeur, long ram, SystemeExploitation os,
            long disqueDur, String carteGraphique, long capaciteBatterie) {
        super(id, nom, reference, prix, resolutionEcran, processeur, ram, os,
                disqueDur, carteGraphique);
        this.capaciteBatterie = capaciteBatterie;
    }

    public long getCapaciteBatterie() { return capaciteBatterie; }
    public void setCapaciteBatterie(long c) { this.capaciteBatterie = c; }

    @Override
    public int garantirAppareil() {
        return 2;
    }

    @Override
    public String toString() {
        return super.toString() + ", batterie=" + capaciteBatterie;
    }
}
