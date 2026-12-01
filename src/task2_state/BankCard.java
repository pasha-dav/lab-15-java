package task2_state;

import common.Logger;

public class BankCard {
    private final String cardNumber;
    private final int correctPin;
    private int wrongPinAttempts = 0;
    private CardState currentState;

    public BankCard(String cardNumber, int correctPin, CardState initialState) {
        this.cardNumber = cardNumber;
        this.correctPin = correctPin;
        this.currentState = initialState;
        Logger.log(getSource(), "Картку створено у стані: " + currentState.getStateName());
    }

    public void setState(CardState newState) {
        Logger.log(getSource(), "Зміна стану: [" + currentState.getStateName() + "] -> [" + newState.getStateName() + "]");
        this.currentState = newState;
    }

    public String getSource() {
        return "Картка *" + cardNumber.substring(cardNumber.length() - 4) + " (" + currentState.getStateName() + ")";
    }

    public boolean verifyPin(int pin) {
        if (pin == correctPin) {
            wrongPinAttempts = 0;
            return true;
        }
        wrongPinAttempts++;
        return false;
    }

    public int getWrongPinAttempts() {
        return wrongPinAttempts;
    }

    public void resetPinAttempts() {
        this.wrongPinAttempts = 0;
    }

    public void activate() { currentState.activate(this); }
    public void pay(double amount, int pin) { currentState.pay(this, amount, pin); }
    public void unblock() { currentState.unblock(this); }
    public void blockPermanently() { currentState.blockPermanently(this); }
    public void reissue() { currentState.reissue(this); }
} 