package partie5;

import java.util.TreeMap;
import java.util.Map;

public class MainTreeMap {
    public static void main(String[] args) {

        TreeMap<Double, String> classement = new TreeMap<>();

        classement.put(14.0, "Ali");
        classement.put(16.5, "Sara");
        classement.put(12.0, "Omar");
        classement.put(18.0, "Imane");

        System.out.println("Classement (du plus faible au plus élevé):");
        for (Map.Entry<Double, String> entry : classement.entrySet()) {
            System.out.println(entry.getValue() + " : " + entry.getKey());
        }
        Map.Entry<Double, String> meilleur = classement.lastEntry();
        System.out.println("\nMeilleur étudiant: " 
                + meilleur.getValue() + " (" + meilleur.getKey() + ")");

        Map.Entry<Double, String> moinsBon = classement.firstEntry();
        System.out.println("Moins bon étudiant: " 
                + moinsBon.getValue() + " (" + moinsBon.getKey() + ")");
        classement.remove(12.0);

        System.out.println("\nAprès suppression:");
        for (Map.Entry<Double, String> entry : classement.entrySet()) {
            System.out.println(entry.getValue() + " : " + entry.getKey());
        }
    }
}
