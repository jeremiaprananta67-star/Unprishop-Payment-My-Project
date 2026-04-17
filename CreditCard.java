 // TODO : Subclass Credit Card untuk UnpriShop (Visa, Mastercard)
public class CreditCard extends Payment {
    
    // TODO : Override method process(int amount) - POLIMORFISME!
    @Override
    public void process(int amount) {
        System.out.println("Menghubungi Bank... Memotong Kartu Kredit Rp " + amount + "... Suksess!");
    }
}