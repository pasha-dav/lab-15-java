package task2_state;

import common.Logger;

public class IssuedState implements CardState {
    @Override
    public String getStateName() { return "Випущена"; }

    @Override
    public void activate(BankCard card) {
        Logger.log(card.getSource(), "Активація картки пройшла успішно.");
        card.setState(new ActiveState());
    }

    @Override
    public void pay(BankCard card, double amount, int pin) {
        Logger.log(card.getSource(), "ВІДМОВА: Спочатку активуйте картку перед проведенням оплати.");
    }

    @Override
    public void unblock(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Картка не заблокована.");
    }

    @Override
    public void blockPermanently(BankCard card) {
        Logger.log(card.getSource(), "Картку анульовано назавжди.");
        card.setState(new PermBlockedState());
    }

    @Override
    public void reissue(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Перевипуск доступний лише для заблокованих назавжди або прострочених карток.");
    }
}