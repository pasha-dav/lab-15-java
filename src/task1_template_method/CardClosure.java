package task1_template_method;

import common.Logger;

public class CardClosure extends BankProductClosure {
    public CardClosure(String clientName, double ownFunds) {
        super("Платіжна картка", clientName, ownFunds);
    }

    @Override
    protected void performFinalCalculations() {
        Logger.log(productName, String.format("Крок 3: Переказ залишку власних коштів (%.2f грн) на транзитний рахунок клієнта.", balanceOrDebt));
    }
}