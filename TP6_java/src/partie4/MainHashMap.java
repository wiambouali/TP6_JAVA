package partie4;
import java.util.HashMap;
import java.util.Map;

public class MainHashMap {
    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();
        notes.put("Ali", 14.0);
        notes.put("Sara", 16.5);
        notes.put("Omar", 12.0);
        notes.put("Imane", 18.0);

        System.out.println("Liste des notes:");
        for (Map.Entry<String, Double> entry : notes.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        String nom = "Sara";
        if (notes.containsKey(nom)) {
            System.out.println("\nNote de " + nom + " : " + notes.get(nom));
        } else {
            System.out.println("\nEtudiant introuvable");
        }
        notes.put("Omar", 15.0);

        notes.remove("Ali");

        System.out.println("\nAprès modification:");
        for (Map.Entry<String, Double> entry : notes.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        double somme = 0;

        for (double note : notes.values()) {
            somme += note;
        }

        double moyenne = somme / notes.size();
        System.out.println("\nMoyenne générale : " + moyenne);
    }
}