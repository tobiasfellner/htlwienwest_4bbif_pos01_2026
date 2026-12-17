public class Motorrad extends Fahrzeug {
    public Motorrad(String marke, String modell, int ps){
        super(marke, modell, ps);
    }

    @Override
    public double getVersicherungsPraemie() {
        return super.getVersicherungsPraemie() * 0.8;
    }
}
