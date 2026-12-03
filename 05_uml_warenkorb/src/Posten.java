public class Posten {
    private  int menge;
    private Produkt produkt;

    public Posten(Produkt produkt, int menge){
        this.produkt = produkt;
        this.menge = menge;
    }

    public int getMenge(){
        return menge;
    }

    public Produkt getProdukt(){
        return produkt;
    }

    public double betrag(){
        return menge * produkt.getPrice();
    }

    public String toString(){
        return String.format("%s %d * %.2f = %.2f", produkt.getBezeichnung(), menge, produkt.getPrice(), betrag());
    }
}
