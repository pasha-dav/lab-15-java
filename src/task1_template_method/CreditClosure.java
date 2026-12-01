package task1_template_method;

import common.Logger;

public class CreditClosure extends BankProductClosure {
    public CreditClosure(String clientName, double remainingDebt) {
        super("Кредит «Готівковий»", clientName, remainingDebt);
    }

    @Override
    protected boolean checkDebt() {
        if (balanceOrDebt > 0) {
            Logger.log(productName, String.format("Крок 2: Виявлено непогашений борг %.2f грн!", balanceOrDebt));
            return false;
        }
        Logger.log(productName, "Крок 2: Перевірка заборгованості — кредит погашено повністю.");
        return true;
    }

    @Override
    protected void performFinalCalculations() {
        Logger.log(productName, "Крок 3: Звірка графіка платежів та закриття позичкового рахунку (залишок 0.00 грн).");
    }
}