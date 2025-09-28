interface ATMState {
    void insertCard();
    void ejectCard();
    void enterPIN(String pin);
    void selectTransaction(String type, int amount);
    void dispenseCash(int amount);
}