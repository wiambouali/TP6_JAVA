package partie3;

import java.util.HashSet;
import java.util.TreeSet;

public class MainSet {
    public static void main(String[] args) {
        HashSet<String> matieres = new HashSet<>();
        matieres.add("Math");
        matieres.add("Physique");
        matieres.add("Informatique");
        matieres.add("Math"); 

        System.out.println("HashSet (sans doublons):");
        for (String m : matieres) {
            System.out.println(m);
        }

        if (matieres.contains("Math")) {
            System.out.println("\nMath existe !");
        }

        matieres.remove("Physique");

        System.out.println("\nAprès suppression:");
        System.out.println(matieres);

        TreeSet<String> matieresTrie = new TreeSet<>();

        matieresTrie.addAll(matieres);

        System.out.println("\nTreeSet (trié):");
        for (String m : matieresTrie) {
            System.out.println(m);
        }
    }
}