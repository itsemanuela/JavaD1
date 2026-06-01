public class Esercizio3 {

    // 1.  il perimetro è la somma dei lati (lato + altroLato) * 2
    double perimetroRettangolo(double lato, double altroLato) {
        return (lato + altroLato) * 2;
    }

    // 2.
    int pariOdispari(int numero) {
        if (numero % 2 == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    // 3.
    double areaTriangolo(double lato, double altroLato, double ultimoLato) {
        double s = (lato + altroLato + ultimoLato) / 2;
        double risultato = s * (s - lato) * (s - altroLato) * (s - ultimoLato);
        return Math.sqrt(risultato);
    }
}