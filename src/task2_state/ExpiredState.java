package task2_state;

import common.Logger;

public class ExpiredState implements CardState {
    @Override
    public String getStateName() { return "Закінчився термін дії"; }

    @Override
    public void activate(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Термін дії картки вичерпано.");
    }

    @Override
    public void pay(BankCard card, double amount, int pin) {
        Logger.log(card.getSource(), "ВІДМОВА: Неможливо оплатити простроченою карткою.");
    }

    @Override
    public void unblock(BankCard card) {
        Logger.log(card.getSource(), "ВІДМОВА: Картка прострочена, а не заблокована.");
    }

    @Override
    public void blockPermanently(BankCard card) {
        Logger.log(card.getSource(), "Прострочену картку переведено в архів (заблоковано назавжди).");
        card.setState(new PermBlockedState());
    }

    @Override
    public void reissue(BankCard card) {
        Logger.log(card.getSource(), "Плановий перевипуск простроченої картки.");
        card.setState(new IssuedState());
    }
}