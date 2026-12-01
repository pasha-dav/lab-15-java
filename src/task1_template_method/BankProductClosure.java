package task1_template_method;

import common.Logger;

public abstract class BankProductClosure {
    protected final String productName;
    protected final String clientName;
    protected double balanceOrDebt;

    public BankProductClosure(String productName, String clientName, double balanceOrDebt) {
        this.productName = productName;
        this.clientName = clientName;
        this.balanceOrDebt = balanceOrDebt;
    }

    public final void closeProduct() {
        Logger.log(productName, "Початок процедури закриття для клієнта: " + clientName);
        identifyClient();
        if (!checkDebt()) {
            Logger.log(productName, "Крок 1: Ідентифікацію клієнта (" + clientName + ") пройдено.");
            Logger.log(productName, "ЗУПИНКА ПРОЦЕСУ: закриття неможливе через наявну заборгованість!");
            return;
        }
        performFinalCalculations();
        withholdTax(); 
        deactivateProduct();
        issueCertificate();
        Logger.log(productName, "Процедуру закриття успішно завершено.");
    }

    private void identifyClient() {
    }

    protected boolean checkDebt() {
        Logger.log(productName, "Крок 2: Перевірка заборгованості — боргів немає.");
        return true;
    }

    protected abstract void performFinalCalculations();

    protected void withholdTax() {
        Logger.log(productName, "Крок 4 (Hook): Утримання податку не застосовується для цього продукту.");
    }

    private void deactivateProduct() {
        Logger.log(productName, "Крок 5: Продукт переведено у статус «Закрито» в системі банку.");
    }

    private void issueCertificate() {
        Logger.log(productName, "Крок 6: Сформовано та видано стандартну довідку про закриття для " + clientName + ".");
    }
}
