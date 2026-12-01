package task3_strategy;

import common.Logger;

public class DepositAccount {
    private final String accountId;
    private final double amount;
    private final double annualRate;
    private final int months;
    private InterestStrategy strategy;

    public DepositAccount(String accountId, double amount, double annualRate, int months, InterestStrategy strategy) {
        this.accountId = accountId;
        this.amount = amount;
        this.annualRate = annualRate;
        this.months = months;
        this.strategy = strategy;
    }

    public void setStrategy(InterestStrategy strategy) {
        Logger.log("Депозит " + accountId, "Зміна схеми нарахування на: «" + strategy.getStrategyName() + "»");
        this.strategy = strategy;
    }

    public void calculateAndLog() {
        double profit = strategy.calculateInterest(amount, annualRate, months);
        Logger.log("Депозит " + accountId, String.format(
                "Алгоритм [%s]: сума %.2f грн, ставка %.1f%%, строк %d міс. -> Дохід: %.2f грн",
                strategy.getStrategyName(), amount, annualRate, months, profit));
    }
}