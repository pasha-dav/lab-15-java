package task2_state;

public interface CardState {
    String getStateName();
    void activate(BankCard card);
    void pay(BankCard card, double amount, int pin);
    void unblock(BankCard card);
    void blockPermanently(BankCard card);
    void reissue(BankCard card);
}