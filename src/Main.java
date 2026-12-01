import common.Logger;
import task1_template_method.*;
import task2_state.*;
import task3_strategy.*;

public class Main {
    public static void main(String[] args) {
        runTask1Scenario();
        System.out.println("\n" + "=".repeat(85) + "\n");
        runTask2Scenario();
        System.out.println("\n" + "=".repeat(85) + "\n");
        runTask3Scenario();
    }

    private static void runTask1Scenario() {
        System.out.println("=== ЗАВДАННЯ 1: ЗАКРИТТЯ БАНКІВСЬКИХ ПРОДУКТІВ (TEMPLATE METHOD) ===");
        Logger.resetTime(9, 0);

        BankProductClosure deposit = new DepositClosure("Ковальчук Олена", 50000.0, 4500.0);
        deposit.closeProduct();

        System.out.println();
        BankProductClosure creditWithDebt = new CreditClosure("Мельник Тарас", 3200.0);
        creditWithDebt.closeProduct();

        System.out.println();
        BankProductClosure card = new CardClosure("Бондар Ірина", 150.0);
        card.closeProduct();
    }

    private static void runTask2Scenario() {
        System.out.println("=== ЗАВДАННЯ 2: СТАН БАНКІВСЬКОЇ КАРТКИ (STATE) ===");
        Logger.resetTime(11, 30);

        BankCard card = new BankCard("4149499100001234", 4589, new IssuedState());
        card.activate();
        card.pay(1250.0, 4589);

        System.out.println("\n--- Спроба 3 рази ввести неправильний PIN ---");
        card.pay(500.0, 1111);
        card.pay(500.0, 2222);
        card.pay(500.0, 3333);
        card.pay(500.0, 4589); // Відхиляється, бо вже заблокована

        System.out.println("\n--- Розблокування, постійне блокування та спроба розблокувати ---");
        card.unblock();
        card.blockPermanently();
        card.unblock(); // Відмова
    }

    private static void runTask3Scenario() {
        System.out.println("=== ЗАВДАННЯ 3: НАРАХУВАННЯ ВІДСОТКІВ (STRATEGY) ===");
        Logger.resetTime(14, 0);

        DepositAccount deposit = new DepositAccount("DEP-777", 100000.0, 12.0, 12, new SimpleEndInterestStrategy());
        deposit.calculateAndLog();

        deposit.setStrategy(new MonthlyCapitalizationStrategy());
        deposit.calculateAndLog();

        deposit.setStrategy(new DailyAccrualStrategy());
        deposit.calculateAndLog();

        System.out.println("\n--- Пролонгація депозиту та додавання нової схеми «Бонусна ставка» ---");
        deposit.setStrategy(new BonusRateStrategy());
        deposit.calculateAndLog();
    }
}