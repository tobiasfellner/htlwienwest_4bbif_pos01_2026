public class Fahrzeug {
    private String marke;
    private String modell;
    int ps;

    public Fahrzeug(String marke, String modell, int ps){
        this.marke = marke;
        this.modell = modell;
        this.ps = ps;
    }

    public String toString(){
        return String.format("Marke: %s, Modell: %s, %d PS", marke, modell, ps);
    }

    public double getVersicherungsPraemie(){
        return this.ps * 12;
    }
}
