public class Azioni {

    // Metodo 1:
    int per(int a, int b) {
        return a * b;
    }

    // Metodo 2:
    String unisci(String testo, int n) {
        return testo + n;
    }

    // Metodo 3:
    String[] aggiungi(String[] lista, String nuova) {
        String[] risultato = new String[6];

        risultato[0] = lista[0];
        risultato[1] = lista[1];
        risultato[2] = nuova;
        risultato[3] = lista[2];
        risultato[4] = lista[3];
        risultato[5] = lista[4];

        return risultato;
    }
}
