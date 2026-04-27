package partie1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainEtudiant {
    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        liste.add(new Etudiant(1, "Ali", 14));
        liste.add(new Etudiant(2, "Sara", 16));
        liste.add(new Etudiant(3, "Yassine", 12));
        liste.add(new Etudiant(4, "Imane", 18));
        liste.add(new Etudiant(5, "Omar", 15));

        System.out.println("Liste des étudiants:");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        String nomRecherche = "Sara";
        for (Etudiant e : liste) {
            if (e.getNom().equalsIgnoreCase(nomRecherche)) {
                System.out.println("Trouvé: " + e);
            }
        }

        int idSupprimer = 3;
        liste.removeIf(e -> e.getId() == idSupprimer);

        Collections.sort(liste, Comparator.comparingDouble(Etudiant::getMoyenne));

        System.out.println("\nAprès tri:");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        Etudiant meilleur = Collections.max(liste, Comparator.comparingDouble(Etudiant::getMoyenne));
        System.out.println("\nMeilleur étudiant: " + meilleur);
    }
}
