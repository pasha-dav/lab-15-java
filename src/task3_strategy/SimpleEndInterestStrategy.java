package task3_strategy;

public class SimpleEndInterestStrategy implements InterestStrategy {
    @Override
    public String getStrategyName() { return "Прості відсотки в кінці строку"; }

    @Override
    public double calculateInterest(double principal, double annualRate, int months) {
        return principal * (annualRate / 100.0) * (months / 12.0);
    }
}