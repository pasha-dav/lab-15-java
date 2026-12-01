package task2_state;

import common.Logger;

public class PermBlockedState implements CardState {
    @Override
    public String getStateName() { return "Заблокована назавжди"; }

    @Override
    public void activate(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Неможливо активувати картку, заблоковану назавжди.");
    }

    @Override
    public void pay(BankCard card, double amount, int pin) {
        Logger.log(card.getSource(), "ВІДМОВА: Операції заблоковано назавжди.");
    }

    @Override
    public void unblock(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Картку заблоковано назавжди, розблокування неможливе!");
    }

    @Override
    public void blockPermanently(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Картка вже заблокована назавжди.");
    }

    @Override
    public void reissue(BankCard card) {
        Logger.log(card.getSource(), "Оформлено перевипуск нової картки замість заблокованої.");
        card.setState(new IssuedState());
    }
}