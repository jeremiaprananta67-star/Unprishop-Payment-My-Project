// TODO : Superclass untuk semua metode pembayaran
public class Payment {
    
    // TODO : Method pertama: process(int amount)
    public void process(int amount) {
        System.out.println("Memproses pembayaran umum: Rp " + amount);
    }
    
    // TODO : OVERLOADING: Method kedua dengan promoCode
    public void process(int amount, String promoCode) {
        System.out.println("Memproses pembayaran: Rp " + amount + 
                          " dengan diskon kode " + promoCode);
    }
}