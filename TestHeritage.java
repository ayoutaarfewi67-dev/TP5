package techstore;

public class TestHeritage {
    public static void main(String[] args) {
        Adulte a1 = new Adulte("Amine", 35, "20111222", "Ingénieur");
        a1.afficherIdentite();
        Enfant e1 = new Enfant("Sami", 10, "20333444", "École primaire");
        Bebe b1 = new Bebe("Lina", 1, "20555666", true);

        System.out.println(a1);
        System.out.println(e1);
        System.out.println(b1);
        System.out.println("getNom() : " + a1.getNom());
        System.out.println("getTelephone() : " + a1.getTelephone());

        TypePersonne type = TypePersonne.ADULTE;
        System.out.println(type);
        for (TypePersonne t : TypePersonne.values()) {
            System.out.println(t);
        }
    }
}
