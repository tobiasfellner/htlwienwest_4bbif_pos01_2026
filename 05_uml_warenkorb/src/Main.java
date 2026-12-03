public class Main {
    public static void main(String[] args) {
        Kunde k = new Kunde("Max");
        Produkt p1 = new Produkt("iPhone 17", 800);
        Produkt p2 = new Produkt("MacBook Pro", 2800);
        Produkt p3 = new Produkt("PS5 Pro", 1500);

        Warenkorb amazon = new Warenkorb();
        amazon.hinzufuegen(p1, 1);
        amazon.hinzufuegen(p2, 1);
        amazon.hinzufuegen(p3, 1);

        k.setWarenkorb(amazon);

        System.out.println(amazon.toString());

    }
}
