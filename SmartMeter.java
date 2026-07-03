public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double openingBalance) {
        this.meterId = meterId;
        this.creditBalance = openingBalance;
        this.valveOpen = true;
    }

    public double loadToken(double amount) {
        this.creditBalance = this.creditBalance + amount;
        this.valveOpen = true;
        return this.creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (this.creditBalance <= 0) {
            return false;
        }

        double cost = litres * 50.0;
        this.creditBalance = this.creditBalance - cost;

        if (this.creditBalance <= 0) {
            this.creditBalance = 0.0;
            this.valveOpen = false;
        }

        return true;
    } 

    public double getCreditBalance() {
        return this.creditBalance;
    }

    public boolean isValveOpen() {
        return this.valveOpen;
    }

    public static void main(String[] args) {
        System.out.println("--- Testing KIS AquaSmart Meter ---");
        
        SmartMeter meter = new SmartMeter("KIS-990", 100.0);
        System.out.println("Initial Balance: UGX " + meter.getCreditBalance());
        System.out.println("Is Valve Open? " + meter.isValveOpen());

        System.out.println("\nConsuming 3 Litres...");
        meter.recordConsumption(3.0);
        System.out.println("Remaining Balance: UGX " + meter.getCreditBalance());
        System.out.println("Is Valve Open? " + meter.isValveOpen());

        System.out.println("\nLoading Fresh Token of UGX 1000...");
        meter.loadToken(1000.0);
        System.out.println("New Balance: UGX " + meter.getCreditBalance());
        System.out.println("Is Valve Open? " + meter.isValveOpen());
    }
}