public class Warenkorb {
    private int anzahl = 0;
    private Posten[] posten = new Posten[10];

    public boolean hinzufuegen(Produkt produkt, int menge){
        if(anzahl < 10){
            Posten p = new Posten(produkt, menge);
            posten[anzahl] = p;
            anzahl++;
            return true;
        }

        return false;
    }

    public double summe(){
        double sum = 0;

        for (int i = 0; i < anzahl; i++) {
            sum += posten[i].betrag();
        }

        return sum;
    }

    public Posten getPosten(int i){
        return posten[i];
    }

    public String toString(){
        String result = "";
        for (int i = 0; i < anzahl; i++) {
            Posten p = posten[i];
            result += String.format("%d. %s%n", (i+1), p.toString());
        }
        result += String.format("======================================%n");
        result += String.format("Gesamtanzahl: %d%n", anzahl);
        result += String.format("Gesamtbetrag: %.2f%n", summe());
        return result;
    }
}
