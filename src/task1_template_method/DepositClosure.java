package task1_template_method;

import common.Logger;

public class DepositClosure extends BankProductClosure {
    private final double accruedInterest;

    public DepositClosure(String clientName, double principal, double accruedInterest) {
        super("Депозит «Стандарт»", clientName, principal);
        this.accruedInterest = accruedInterest;
    }

    @Override
    protected void performFinalCalculations() {
        double total = balanceOrDebt + accruedInterest;
        Logger.log(productName, String.format("Крок 3: Нараховано відсотки %.2f грн. До виплати (брутто): %.2f грн.", accruedInterest, total));
    }

    @Override
    protected void withholdTax() {
        double tax = accruedInterest * 0.195; // 18% ПДФО + 1.5% ВЗ
        Logger.log(productName, String.format("Крок 4 (Hook): Утримано податок з відсотків у розмірі %.2f грн.", tax));
    }
}