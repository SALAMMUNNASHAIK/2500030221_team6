public class InsuranceBillingStrategy implements BillingStrategy {
    public double calculateBill(double dailyRate, int daysStayed, boolean hasInsurance) {
        double total = dailyRate * daysStayed;
        if (hasInsurance) {
            double discount = total *0.30; 
            return total - discount;
        }
        return total;
    }
}
