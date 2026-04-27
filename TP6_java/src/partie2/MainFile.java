package partie2;
import java.util.LinkedList;

public class MainFile {
    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        file.add(new Client(1, "Ali"));
        file.add(new Client(2, "Sara"));
        file.add(new Client(3, "Omar"));

        System.out.println("File d'attente:");
        for (Client c : file) {
            System.out.println(c);
        }

        System.out.println("\nClient servi: " + file.removeFirst());

        file.addLast(new Client(4, "Imane"));

        System.out.println("\nClient en tête: " + file.getFirst());

        System.out.println("\nFile finale:");
        for (Client c : file) {
            System.out.println(c);
        }
    }
}