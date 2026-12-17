import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Fahrzeug> fahrzeuge = new ArrayList<>();
        Auto x3 = new Auto("BMW", "x3", 180, 5);

        fahrzeuge.add(x3);
        fahrzeuge.add(new Auto("BMW", "6", 320, 5));

        Motorrad bmwMotorrad = new Motorrad("bmw", "120", 40);
        fahrzeuge.add(bmwMotorrad);
        KawasakiMotorrad kawasakiMotorrad = new KawasakiMotorrad( "1", 40);
        fahrzeuge.add(kawasakiMotorrad);


        for (Fahrzeug f : fahrzeuge){
            System.out.println(f.toString());
            System.out.println("Versicherungsprämie: "+ f.getVersicherungsPraemie());

            if(f instanceof Auto a){
                System.out.println("Anzahl der Sitze: " + a.getAnzSitze());
            }
        }
    }
}
