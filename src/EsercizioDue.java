import java.util.Scanner;

public class EsercizioDue {
    public static void main(String[] args) {

        // Creo oggetto
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci la prima stringa:");
        String s1 = input.nextLine();

        System.out.println("Inserisci la seconda stringa:");
        String s2 = input.nextLine();

        System.out.println("Inserisci la terza stringa:");
        String s3 = input.nextLine();

        // Stampa in ordine di inserimento
        System.out.println("Ordine normale:");
        System.out.println(s1 + " " + s2 + " " + s3);

        // Stampa in ordine inverso
        System.out.println("Ordine inverso:");
        System.out.println(s3 + " " + s2 + " " + s1);

        input.close();
    }
}