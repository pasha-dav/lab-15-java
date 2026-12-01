package task3_strategy;

public interface InterestStrategy {
    String getStrategyName();
    double calculateInterest(double principal, double annualRate, int months);
}