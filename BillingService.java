abstract class BillingService {
    protected BillingStrategy strategy;
    abstract double calculateBill(Patient p);
}