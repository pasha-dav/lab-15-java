package task2_state;

import common.Logger;

public class ActiveState implements CardState {
    @Override
    public String getStateName() { return "Активна"; }

    @Override
    public void activate(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Картка вже активована.");
    }

    @Override
    public void pay(BankCard card, double amount, int pin) {
        if (card.verifyPin(pin)) {
            Logger.log(card.getSource(), String.format("Оплата на суму %.2f грн успішно проведена!", amount));
        } else {
            int attempts = card.getWrongPinAttempts();
            Logger.log(card.getSource(), "Неправильний PIN-код! Спроба " + attempts + " з 3.");
            if (attempts >= 3) {
                Logger.log(card.getSource(), "Перевищено ліміт спроб введення PIN-коду!");
                card.setState(new TempBlockedState());
            }
        }
    }

    @Override
    public void unblock(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Картка вже активна, розблокування не потрібне.");
    }

    @Override
    public void blockPermanently(BankCard card) {
        Logger.log(card.getSource(), "Ініційовано повне блокування картки (втрата/компрометація).");
        card.setState(new PermBlockedState());
    }

    @Override
    public void reissue(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Діючу активну картку не можна перевипустити без блокування.");
    }
}