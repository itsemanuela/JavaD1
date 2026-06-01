import java.util.Arrays;

public class Main {
    public static void main(String[] args) {


        Azioni strumenti = new Azioni();

        // Prova 1: Moltiplica
        int r1 = strumenti.per(5, 10);
        System.out.println("Prodotto: " + r1);

        // Prova 2: Concatena
        String r2 = strumenti.unisci("Voto ", 30);
        System.out.println("Unione: " + r2);

        // Prova 3: Array
        String[] ingredienti = {"farina", "uova", "burro", "latte", "sale"};
        String[] finale = strumenti.aggiungi(ingredienti, "zucchero");

        System.out.println("Lista finale: " + Arrays.toString(finale));
    }
}