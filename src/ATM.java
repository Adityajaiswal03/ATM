class ATM {
    private ATMState currentState;
    private int balance;

    public ATM(int initialBalance) {
        this.balance = initialBalance;
        this.currentState = new IdleState(this);
    }

    public void setCurrentState(ATMState state) {
        this.currentState = state;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    // Delegate methods
    public void insertCard() { currentState.insertCard(); }
    public void ejectCard() { currentState.ejectCard(); }
    public void enterPIN(String pin) { currentState.enterPIN(pin); }
    public void selectTransaction(String type, int amount) { currentState.selectTransaction(type, amount); }
    public void dispenseCash(int amount) { currentState.dispenseCash(amount); }
}