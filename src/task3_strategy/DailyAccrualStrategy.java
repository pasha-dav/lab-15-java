package task3_strategy;

public class DailyAccrualStrategy implements InterestStrategy {
    @Override
    public String getStrategyName() { return "Щоденне нарахування (365 днів)"; }

    @Override
    public double calculateInterest(double principal, double annualRate, int months) {
        int days = months * 30;
        double dailyRate = (annualRate / 100.0) / 365.0;
        double totalAmount = principal * Math.pow(1 + dailyRate, days);
        return totalAmount - principal;
    }
}