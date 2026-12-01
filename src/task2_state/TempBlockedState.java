package task2_state;

import common.Logger;

public class TempBlockedState implements CardState {
    @Override
    public String getStateName() { return "Тимчасово заблокована"; }

    @Override
    public void activate(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Використайте операцію розблокування.");
    }

    @Override
    public void pay(BankCard card, double amount, int pin) {
        Logger.log(card.getSource(), "ВІДМОВА: Платіж відхилено, картка тимчасово заблокована.");
    }

    @Override
    public void unblock(BankCard card) {
        card.resetPinAttempts();
        Logger.log(card.getSource(), "Картку успішно розблоковано після підтвердження особи.");
        card.setState(new ActiveState());
    }

    @Override
    public void blockPermanently(BankCard card) {
        Logger.log(card.getSource(), "Переведення з тимчасового у постійне блокування.");
        card.setState(new PermBlockedState());
    }

    @Override
    public void reissue(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Спочатку заблокуйте картку назавжди для перевипуску.");
    }
}