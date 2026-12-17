package techstore;

public abstract class Ordinateur extends AppareilInformatique {
    private long disqueDur;
    private String carteGraphique;

    public Ordinateur(int id, String nom, String reference, 
    		double prix,
            double resolutionEcran, String processeur, long ram,
            SystemeExploitation os, long disqueDur, 
            String carteGraphique) {
        super(id, nom, reference, prix, resolutionEcran,
        		processeur, ram, os);
        this.disqueDur = disqueDur;
        this.carteGraphique = carteGraphique;
    }

    public long getDisqueDur() { return disqueDur; }
    public String getCarteGraphique() { return carteGraphique; }
    public void setDisqueDur(long disqueDur) { this.disqueDur = disqueDur; }
    public void setCarteGraphique(String c) { this.carteGraphique = c; }

    @Override
    public abstract int garantirAppareil();

    @Override
    public String toString() {
        return super.toString() + ", disqueDur=" + disqueDur + ", carteGraphique=" + carteGraphique;
    }
}
