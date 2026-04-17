// TODO : UnpriShop Main Payment Gateway

 // TODO : Demo Polymorphism + Upcasting + Downcasting

public class MainGateway {
    public static void main(String[] args) {
        
        // TODO : Array Payment[] dengan UP-CASTING
        Payment[] payments = new Payment[2];
        payments[0] = new EWallet(); 
        // TODO : <span style="color: yellow; font-weight: bold;">↑ UP-CASTING: EWallet → Payment</span>
        
        payments[1] = new CreditCard();
        // TODO : <span style="color: yellow; font-weight: bold;">↑ UP-CASTING: CreditCard → Payment</span>
        
        System.out.println("================= UNPRISHOP PAYMENT GATEWAY ===================");
        System.out.println("Processing Rp 100.000...\n");
        
        // TODO : LOOPING + POLYMORPHISM
        for (Payment payment : payments) {
            payment.process(100000);  // TODO : Dynamic Dispatch! 🪄
            
            // TODO : instanceof + DOWN-CASTING untuk EWallet only
            if (payment instanceof EWallet) {
                EWallet ewallet = (EWallet) payment;
                // TODO : <span style="color: yellow; font-weight: bold;">↓ DOWN-CASTING: Payment → EWallet</span>
                ewallet.inputPin();
            }
            System.out.println(); // TODO : Spacing
        }
        
        // TODO : Demo OVERLOADING
        System.out.println("====================== OVERLOADING DEMO =========================");
        Payment promoPayment = new Payment();
        promoPayment.process(50000, "UNPRI THEBEST CHOISE");
    }
}