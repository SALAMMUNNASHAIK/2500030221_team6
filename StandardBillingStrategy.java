public class StandardBillingStrategy implements BillingStrategy {
    public double calculateBill(double dailyRate, int daysStayed, boolean hasInsurance) {
        return dailyRate * daysStayed;
    }
}
