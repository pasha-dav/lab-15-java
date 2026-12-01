package task3_strategy;

public class BonusRateStrategy implements InterestStrategy {
    @Override
    public String getStrategyName() { return "Бонусна ставка (+2% при пролонгації)"; }

    @Override
    public double calculateInterest(double principal, double annualRate, int months) {
        double bonusRate = annualRate + 2.0;
        return principal * (bonusRate / 100.0) * (months / 12.0);
    }
}