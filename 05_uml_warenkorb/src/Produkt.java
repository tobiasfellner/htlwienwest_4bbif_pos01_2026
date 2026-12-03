public class Produkt {
    private String bezeichnung;
    private double price;

    public Produkt(String bezeichnung, double price){
        this.bezeichnung = bezeichnung;
        this.price = price;
    }

    public String getBezeichnung(){
        return bezeichnung;
    }

    public double getPrice(){
        return price;
    }
}
