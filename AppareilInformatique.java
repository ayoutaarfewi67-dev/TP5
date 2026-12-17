package techstore;
public abstract class AppareilInformatique extends Article implements Garantissable {
    private double resolutionEcran;
    private String processeur;
    private long ram;
    private SystemeExploitation systemeExploitaion;

    public AppareilInformatique(int id, String nom, String reference, double prix,
            double resolutionEcran, String processeur, long ram,
            SystemeExploitation systemeExploitaion) {
        super(id, nom, reference, prix);
        this.resolutionEcran = resolutionEcran;
        this.processeur = processeur;
        this.ram = ram;
        this.systemeExploitaion = systemeExploitaion;
    }

    public double getResolutionEcran() { return resolutionEcran; }
    public String getProcesseur() { return processeur; }
    public long getRam() { return ram; }
    public SystemeExploitation getSystemeExploitaion() { return systemeExploitaion; }
    public void setResolutionEcran(double r) { this.resolutionEcran = r; }
    public void setProcesseur(String processeur) { this.processeur = processeur; }
    public void setRam(long ram) { this.ram = ram; }
    public void setSystemeExploitaion(SystemeExploitation s) { this.systemeExploitaion = s; }

    public abstract int garantirAppareil();
    @Override
    public String toString() {
        return super.toString() + ", ecran=" + resolutionEcran + ", processeur=" + processeur
                + ", ram=" + ram + ", os=" + systemeExploitaion;
    }
}
