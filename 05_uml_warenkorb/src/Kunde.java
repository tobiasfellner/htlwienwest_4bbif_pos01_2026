public class Kunde {
    private String name;
    private Warenkorb warenkorb;

    public Kunde(String name){
        this.name = name;
    }

    public String getName(){
        return  name;
    }

    public Warenkorb getWarenkorb(){
        return warenkorb;
    }

    public void setWarenkorb(Warenkorb warenkorb){
        this.warenkorb = warenkorb;
    }
}
