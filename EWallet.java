// TODO : E-Wallet Payment Implementation
public class EWallet extends Payment {
    
    // TODO :OVERRIDE method process(int amount)
    @Override
    public void process(int amount) {
        System.out.println("Memotong saldo E-Wallet sebesar Rp " + amount + "... Suksess!");
    }
    
    // TODO : Method KHUSUS E-Wallet
    public void inputPin() {
        System.out.println("Memasukkan 6 digit PIN E-Wallet...");
    }
}