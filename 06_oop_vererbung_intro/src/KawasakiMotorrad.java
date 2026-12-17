public class KawasakiMotorrad extends Motorrad{
    public KawasakiMotorrad(String modell, int ps){
        super("Kawasaki", modell, ps);
    }

    @Override
    public double getVersicherungsPraemie() {
        return super.getVersicherungsPraemie() + 5;
    }
}
