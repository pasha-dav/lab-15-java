package task3_strategy;

public class MonthlyCapitalizationStrategy implements InterestStrategy {
    @Override
    public String getStrategyName() { return "Щомісячна капіталізація"; }

    @Override
    public double calculateInterest(double principal, double annualRate, int months) {
        double monthlyRate = (annualRate / 100.0) / 12.0;
        double totalAmount = principal * Math.pow(1 + monthlyRate, months);
        return totalAmount - principal;
    }
}