public class Auto extends Fahrzeug {
    private int anzTueren;
    private int anzSitze;

    public Auto(String marke, String modell, int ps, int anzTueren){
        super(marke, modell, ps);
        this.anzTueren = anzTueren;
        this.anzSitze = 5;
    }

    @Override
    public String toString() {
        String basis = super.toString();
        return basis + ", " + this.anzTueren + " Tueren";
    }

    public int getAnzSitze(){
        return this.anzSitze;
    }
}
