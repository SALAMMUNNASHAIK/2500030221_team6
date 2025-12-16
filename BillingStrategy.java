public interface BillingStrategy {
    double calculateBill(double dailyRate, int daysStayed, boolean hasInsurance);
}
