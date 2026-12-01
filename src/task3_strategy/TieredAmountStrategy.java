package task3_strategy;

public class TieredAmountStrategy implements InterestStrategy {
    @Override
    public String getStrategyName() { return "Ступінчаста ставка залежно від суми"; }

    @Override
    public double calculateInterest(double principal, double annualRate, int months) {
        double effectiveRate = principal >= 100000 ? annualRate + 1.5 : annualRate;
        return principal * (effectiveRate / 100.0) * (months / 12.0);
    }
}